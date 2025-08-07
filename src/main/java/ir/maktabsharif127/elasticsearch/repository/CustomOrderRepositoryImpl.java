package ir.maktabsharif127.elasticsearch.repository;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.aggregations.*;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders;
import ir.maktabsharif127.elasticsearch.entities.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchAggregations;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.SqlQuery;
import org.springframework.data.elasticsearch.core.sql.SqlResponse;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Repository
@SuppressWarnings("unchecked")
public class CustomOrderRepositoryImpl implements CustomOrderRepository {
    private final ElasticsearchClient elasticClient;
    private final ElasticsearchTemplate elasticsearchTemplate;

    @Override
    public Double avgTotalPrice() {
        AverageAggregation totalPrice = AggregationBuilders.avg().field("totalPrice").build();
        NativeQuery query = NativeQuery.builder()
                .withAggregation("avg_totalPrice", totalPrice._toAggregation()).withMaxResults(0).build();
        SearchHits<Order> result = elasticsearchTemplate.search(query, Order.class);
        ElasticsearchAggregations aggregations = (ElasticsearchAggregations) result.getAggregations();
        System.out.println(aggregations);
        return aggregations.get("avg_totalPrice").aggregation().getAggregate().avg().value();
    }

    public Long numberOfExpensiveOrders(Double threshold) {
        RangeAggregation expensiveOrders = AggregationBuilders
                .range()
                .field("totalPrice")
                .ranges(r -> r.from(threshold)).build();
        NativeQuery query = NativeQuery.builder()
                .withAggregation("expensive_orders", expensiveOrders._toAggregation()).withMaxResults(0).build();
        SearchHits<Order> search = elasticsearchTemplate.search(query, Order.class);
        ElasticsearchAggregations aggregations = (ElasticsearchAggregations) search.getAggregations();
        return aggregations.get("expensive_orders")
                .aggregation().getAggregate().range().buckets().array().getFirst().docCount();
    }

    public Map<String, Long> numberOfOrdersByProductName() {
        Aggregation aggregation = Aggregation.of(b -> b
                .terms(t -> t
                        .field("products.name").size(1000)));
        Aggregation orderByProduct = Aggregation.of(b -> b
                .nested(n -> n
                        .path("products"))
                .aggregations("order_by_products", aggregation));
        NativeQuery query = NativeQuery.builder()
                .withAggregation("products", orderByProduct).withMaxResults(0).build();
        SearchHits<Order> result = elasticsearchTemplate.search(query, Order.class);
        ElasticsearchAggregations aggregations = (ElasticsearchAggregations) result.getAggregations();
        List<StringTermsBucket> orderByProducts = aggregations.get("products")
                .aggregation().getAggregate().nested().aggregations().get("order_by_products").sterms().buckets().array();
        Map<String, Long> resultMap = new HashMap<>();
        orderByProducts.forEach(b -> resultMap.put(b.key().stringValue(), b.docCount()));
        return resultMap;
    }

    public List<Order> filter(Long customerId, String productName) {
        Query query = QueryBuilders.bool(b -> b
                .must(m -> m.match(ma -> ma
                        .field("customerId").query(customerId)))
                .must(mas -> mas
                        .nested(nes -> nes.path("products")
                                .query(q -> q
                                        .match(mac -> mac.field("products.name").query(productName))))));
        NativeQuery nativeQuery = NativeQuery.builder().withQuery(query).build();
        return elasticsearchTemplate.search(nativeQuery, Order.class).stream().map(SearchHit::getContent).toList();
    }

    @Override
    public Long countOrderBySql() {
        SqlResponse search = elasticsearchTemplate.search(
                SqlQuery.builder("select count(*) from orders").build()
        );
        return Long.valueOf(search.getRows().getFirst().get(search.getColumns().getFirst()).toString());
    }
}
