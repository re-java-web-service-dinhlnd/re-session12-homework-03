package com.re.service;

import com.re.exception.ResourceNotFoundException;
import com.re.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(Long id) {
        return orders.stream()
            .filter(order -> order.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public Order addOrder(Order order) {
        order.setId(counter.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order orderDetails) {
        Order order = getOrderById(id);
        order.setCustomerName(orderDetails.getCustomerName());
        order.setProduct(orderDetails.getProduct());
        order.setQuantity(orderDetails.getQuantity());
        order.setTotalAmount(orderDetails.getTotalAmount());
        return order;
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orders.remove(order);
    }
}
