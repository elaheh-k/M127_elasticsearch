package ir.maktabsharif127.elasticsearch.controller;

import ir.maktabsharif127.elasticsearch.entities.Order;
import ir.maktabsharif127.elasticsearch.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/avg")
    public ResponseEntity<Double> avgTotalPrice() {
        return ResponseEntity.ok(orderService.avgTotalPrice());
    }

    @GetMapping("/expensive-orders")
    public ResponseEntity<Long> numberOfExpensiveOrders(@RequestParam Double threshold) {
        return ResponseEntity.ok(orderService.numberOfExpensiveOrders(threshold));
    }

    @GetMapping("/order-per-product")
    public ResponseEntity<Map<String, Long>> numberOfOrdersByProductName() {
        return ResponseEntity.ok(orderService.numberOfOrdersByProductName());
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Order>> filter(@RequestParam Long customerId,@RequestParam String productName) {
        return ResponseEntity.ok(orderService.filter(customerId, productName));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countOrderBySql() {
        return ResponseEntity.ok(orderService.countOrderBySql());
    }


}
