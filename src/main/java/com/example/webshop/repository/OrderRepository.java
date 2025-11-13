package com.example.webshop.repository;

import com.example.webshop.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong nextOrderId = new AtomicLong(1);

    public List<Order> findAll() {
        return new ArrayList<>(orders);
    }

    public Optional<Order> findById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst();
    }

    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(nextOrderId.getAndIncrement());
        } else {
            orders.removeIf(o -> o.getId().equals(order.getId()));
        }
        orders.add(order);
        return order;
    }
}