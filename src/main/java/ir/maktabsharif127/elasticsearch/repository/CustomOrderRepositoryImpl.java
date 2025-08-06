package ir.maktabsharif127.elasticsearch.repository;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._helpers.esql.EsqlAdapter;
import co.elastic.clients.elasticsearch._helpers.esql.EsqlAdapterBase;
import co.elastic.clients.elasticsearch._helpers.esql.objects.ObjectsEsqlAdapter;
import co.elastic.clients.elasticsearch._types.aggregations.*;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.sql.QueryResponse;
import co.elastic.clients.json.JsonData;
import co.elastic.clients.json.ObjectBuilderDeserializer;
import co.elastic.clients.util.ObjectBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import ir.maktabsharif127.elasticsearch.entities.Customer;
import ir.maktabsharif127.elasticsearch.entities.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RequiredArgsConstructor
@Repository
public class CustomOrderRepositoryImpl implements CustomOrderRepository {
    private final ElasticsearchClient elasticClient;
    private final ElasticsearchTemplate elasticsearchTemplate;

    @Override
    public Aggregate avgTotalPrice() throws IOException {
        AverageAggregation totalPrice = AggregationBuilders.avg().field("totalPrice").build();
        SearchResponse<Void> search = elasticClient.search(b->b.index("orders")
                .aggregations("avg_totalPrice", totalPrice).size(0));
        return search.aggregations().get("avg_totalPrice");
    }

    public Long numberOfExpensiveOrders(Double threshold) throws IOException {
        RangeAggregation expensiveOrders = AggregationBuilders
                .range()
                .field("totalPrice")
                .ranges(r -> r.from(threshold)).build();
        SearchResponse<Void> search = elasticClient
                .search(b->b.index("orders")
                        .aggregations("expensive_order", expensiveOrders).size(0));
        return search.aggregations().get("expensive_order").range().buckets().array().getFirst().docCount();
    }

    public Map<String, Long> numberOfOrdersByProductName() throws IOException {
        Aggregation aggregation = Aggregation.of(b -> b.terms(t -> t.field("products.name").size(1000)));
        Aggregation orderByProduct = Aggregation.of(b -> b.nested(n -> n.path("products"))
                .aggregations("order_by_products", aggregation));
        SearchResponse<Void> search = elasticClient
                .search(b->b.index("orders")
                        .aggregations("products", orderByProduct).size(0));
        Aggregate products = search.aggregations().get("products");
        List<StringTermsBucket> orderByProducts = products
                .nested()
                .aggregations().get("order_by_products").sterms().buckets().array();
        Map<String, Long> result = new HashMap<>();
        orderByProducts.forEach(b-> result.put(b.key().stringValue(), b.docCount()));
        return result;
    }

    public List<Order> filter(Long customerId, String productName) {
        Query query = QueryBuilders.bool(b->b
                .must(m->m.match(ma->ma
                        .field("customerId").query(customerId)))
                .must(mas->mas
                        .nested(nes->nes.path("products")
                                .query(q->q
                                        .match(mac->mac.field("products.name").query(productName))))));
        NativeQuery nativeQuery = NativeQuery.builder().withQuery(query).build();
        return elasticsearchTemplate.search(nativeQuery, Order.class).stream().map(SearchHit::getContent).toList();
    }

    @Override
    public Long countOrderBySql() throws IOException {
        QueryResponse response = elasticClient.sql().query(b -> b
                .query("select count(*) from orders")
        );
        return response.rows().getFirst().getFirst().to(Long.class);
    }
}
