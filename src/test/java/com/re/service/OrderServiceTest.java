package com.re.service;

import com.re.exception.ResourceNotFoundException;
import com.re.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        Order order = new Order(null, "Alice", "Laptop", 1, 1200.0);
        orderService.addOrder(order);

        List<Order> result = orderService.getAllOrders();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void getOrderById_Found() {
        Order order = new Order(null, "Bob", "Phone", 2, 800.0);
        Order savedOrder = orderService.addOrder(order);

        Order result = orderService.getOrderById(savedOrder.getId());

        assertNotNull(result);
        assertEquals(savedOrder.getId(), result.getId());
        assertEquals("Bob", result.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        Exception exception = assertThrows(ResourceNotFoundException.class, () -> {
            orderService.getOrderById(99L);
        });

        assertEquals("Order not found with id: 99", exception.getMessage());
    }

    @Test
    void addOrder_Success() {
        Order order = new Order(null, "Charlie", "Tablet", 1, 300.0);

        Order result = orderService.addOrder(order);

        assertNotNull(result.getId());
        assertEquals("Charlie", result.getCustomerName());
        assertEquals(1, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        Order order = new Order(null, "Dave", "Monitor", 1, 200.0);
        Order savedOrder = orderService.addOrder(order);

        Order updatedInfo = new Order(null, "Dave Updated", "Monitor 4K", 2, 500.0);

        Order result = orderService.updateOrder(savedOrder.getId(), updatedInfo);

        assertEquals("Dave Updated", result.getCustomerName());
        assertEquals("Monitor 4K", result.getProduct());
        assertEquals(2, result.getQuantity());
        assertEquals(500.0, result.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        Order order = new Order(null, "Eve", "Mouse", 1, 50.0);
        Order savedOrder = orderService.addOrder(order);
        assertEquals(1, orderService.getAllOrders().size());

        orderService.deleteOrder(savedOrder.getId());

        assertEquals(0, orderService.getAllOrders().size());
    }
}
