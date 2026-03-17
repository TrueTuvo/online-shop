package com.onlineshop.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.onlineshop.product.entity.Product;
import com.onlineshop.product.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void createProduct(Product product) {
        productRepository.save(product);
    }

}
