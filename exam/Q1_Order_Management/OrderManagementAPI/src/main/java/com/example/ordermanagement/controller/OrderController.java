package com.example.ordermanagement.controller;

import com.example.ordermanagement.model.Order;
import com.example.ordermanagement.repository.OrderRepository;
import jakarta.validation.Valid;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable int id) {
        return orderRepository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Order not found")));
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@Valid @RequestBody Order order) {
        if (!isAllowedStatus(order.getStatus())) {
            return ResponseEntity.badRequest().body(Map.of(
                    "message", "Status must be Pending, Shipped, Delivered or Cancelled"));
        }
        try {
            orderRepository.insert(order);
            return ResponseEntity.status(HttpStatus.CREATED).body(order);
        } catch (DuplicateKeyException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Order ID already exists"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable int id, @Valid @RequestBody Order order) {
        if (!isAllowedStatus(order.getStatus())) {
            return ResponseEntity.badRequest().body(Map.of(
                    "message", "Status must be Pending, Shipped, Delivered or Cancelled"));
        }
        if (orderRepository.update(id, order) == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Order not found"));
        }
        order.setOrderId(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/filter/{status}")
    public List<Order> filterOrders(@PathVariable String status) {
        return orderRepository.findByStatusAndQuantity(normalizeStatus(status));
    }

    @GetMapping("/summary/total")
    public Map<String, Double> getTotalOrderValue() {
        return Map.of("totalOrderValue", orderRepository.getTotalOrderValue());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable int id) {
        // The assignment rule: delete only orders whose status is Cancelled.
        var order = orderRepository.findById(id);
        if (order.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Order not found"));
        }
        if (!"Cancelled".equalsIgnoreCase(order.get().getStatus())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Only Cancelled orders can be deleted"));
        }
        orderRepository.delete(id);
        return ResponseEntity.ok(Map.of("message", "Cancelled order deleted"));
    }

    private boolean isAllowedStatus(String status) {
        return status != null && List.of("Pending", "Shipped", "Delivered", "Cancelled")
                .contains(normalizeStatus(status));
    }

    private String normalizeStatus(String status) {
        if (status == null) return "";
        return switch (status.trim().toLowerCase()) {
            case "pending" -> "Pending";
            case "shipped" -> "Shipped";
            case "delivered" -> "Delivered";
            case "cancelled" -> "Cancelled";
            default -> status;
        };
    }
}
