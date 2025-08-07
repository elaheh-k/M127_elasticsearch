package ir.maktabsharif127.elasticsearch.service;

import ir.maktabsharif127.elasticsearch.entities.Order;
import ir.maktabsharif127.elasticsearch.repository.CustomOrderRepository;
import ir.maktabsharif127.elasticsearch.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl extends BaseServiceImpl<Order, OrderRepository> implements OrderService {

    private final CustomOrderRepository customOrderRepository;

    public OrderServiceImpl(OrderRepository repository, CustomOrderRepository customOrderRepository) {
        super(repository);
        this.customOrderRepository = customOrderRepository;
    }


    @Override
    public Double avgTotalPrice() {
        return customOrderRepository.avgTotalPrice();
    }

    @Override
    public Long numberOfExpensiveOrders(Double threshold) {
        return customOrderRepository.numberOfExpensiveOrders(threshold);
    }

    @Override
    public Map<String, Long> numberOfOrdersByProductName() {
        return customOrderRepository.numberOfOrdersByProductName();
    }

    @Override
    public List<Order> filter(Long customerId, String productName) {
        return customOrderRepository.filter(customerId, productName);
    }

    @Override
    public Long countOrderBySql() {
        return customOrderRepository.countOrderBySql();
    }
}
