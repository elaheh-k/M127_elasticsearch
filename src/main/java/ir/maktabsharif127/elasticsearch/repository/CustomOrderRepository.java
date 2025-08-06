package ir.maktabsharif127.elasticsearch.repository;

import co.elastic.clients.elasticsearch._types.aggregations.Aggregate;
import ir.maktabsharif127.elasticsearch.entities.Order;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface CustomOrderRepository {

    Aggregate avgTotalPrice() throws IOException;

    Long numberOfExpensiveOrders(Double threshold) throws IOException;

    Map<String, Long> numberOfOrdersByProductName() throws IOException;

    List<Order> filter(Long customerId, String productName);

    Long countOrderBySql() throws IOException;



}
