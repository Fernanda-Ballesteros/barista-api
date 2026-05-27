package com.starbucks.barista_api.service;

import com.starbucks.barista_api.model.Order;
import com.starbucks.barista_api.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getActiveOrders() {
        return orderRepository.findByStatus("IN_PROGRESS");
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public Order createOrder(Order order) {
        order.setStatus("PENDING");
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order updated) {
        return orderRepository.findById(id).map(order -> {
            order.setCustomerName(updated.getCustomerName());
            order.setStatus(updated.getStatus());
            order.setPaymentMethod(updated.getPaymentMethod());
            order.setTotal(updated.getTotal());
            return orderRepository.save(order);
        }).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}