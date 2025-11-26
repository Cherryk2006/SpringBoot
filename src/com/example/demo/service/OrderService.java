package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public Order add(Order order) {
        order.setCreatedAt(LocalDateTime.now());
        order.setTotalCost(order.calculateTotalCost());
        return orderRepository.save(order);
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }

    public Order update(Long id, Order updatedOrder) {
        Order existing = getOrder(id);

        if (existing == null) return null;

        existing.setProducts(updatedOrder.getProducts());
        existing.setTotalCost(updatedOrder.calculateTotalCost());

        return orderRepository.save(existing);
    }
}
