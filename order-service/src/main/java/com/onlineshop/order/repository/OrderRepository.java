package com.onlineshop.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.onlineshop.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
