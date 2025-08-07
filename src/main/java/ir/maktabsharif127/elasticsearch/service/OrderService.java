package ir.maktabsharif127.elasticsearch.service;

import ir.maktabsharif127.elasticsearch.entities.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

public interface OrderService extends BaseService<Order>{
    Double avgTotalPrice();

    Long numberOfExpensiveOrders(Double threshold);

    Map<String, Long> numberOfOrdersByProductName();

    List<Order> filter(Long customerId, String productName);

    Long countOrderBySql();

}
