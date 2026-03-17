package com.onlineshop.order.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.onlineshop.order.client.ProductClient;
import com.onlineshop.order.entity.Order;
import com.onlineshop.order.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    public void placeOrder(Order order) {
        order.setOrderNumber(UUID.randomUUID().toString());
        orderRepository.save(order);
    }

}
