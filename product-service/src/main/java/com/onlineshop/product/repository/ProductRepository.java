package com.onlineshop.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.onlineshop.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
