package com.example.webshop.controller;

import com.example.webshop.dto.CreateOrderRequest;
import com.example.webshop.dto.OrderResponse;
import com.example.webshop.model.CustomerInfo;
import com.example.webshop.model.Order;
import com.example.webshop.model.OrderItem;
import com.example.webshop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        try {
            CustomerInfo customerInfo = new CustomerInfo(
                request.getCustomerInfo().getName(),
                request.getCustomerInfo().getAddress(),
                request.getCustomerInfo().getEmail()
            );

            List<OrderItem> orderItems = request.getItems().stream()
                .map(item -> new OrderItem(item.getProductId(), item.getQuantity(), 0.0))
                .collect(Collectors.toList());

            Order order = orderService.createOrder(customerInfo, orderItems);

            OrderResponse response = new OrderResponse(
                order.getId(),
                "Order created successfully",
                order.getTotalAmount(),
                order.getOrderDate()
            );

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                new OrderResponse(null, "Error: " + e.getMessage(), 0.0, null)
            );
        }
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}