package com.example.webshop.service;

import com.example.webshop.model.*;
import com.example.webshop.repository.OrderRepository;
import com.example.webshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;

    public Order createOrder(CustomerInfo customerInfo, List<OrderItem> items) {
        validateOrder(items);

        double totalAmount = calculateTotalAmount(items);
        
        Order order = new Order(
            null,
            customerInfo,
            items,
            totalAmount,
            LocalDateTime.now()
        );

        return orderRepository.save(order);
    }

    private void validateOrder(List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        for (OrderItem item : items) {
            if (!productService.isProductAvailable(item.getProductId(), item.getQuantity())) {
                throw new IllegalArgumentException(
                    "Product with ID " + item.getProductId() + " is not available in requested quantity"
                );
            }
        }
    }

    private double calculateTotalAmount(List<OrderItem> items) {
        double total = 0.0;
        
        for (OrderItem item : items) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException(
                        "Product with ID " + item.getProductId() + " not found"
                    ));
            
            item.setPriceAtPurchase(product.getPrice());
            total += product.getPrice() * item.getQuantity();
        }
        
        return total;
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}