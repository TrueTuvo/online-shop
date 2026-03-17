package com.onlineshop.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Order Service placeholder — full implementation coming in Phase 2.
 *
 * @EnableFeignClients — tells Spring to scan for interfaces annotated with @FeignClient
 *   and create proxy implementations that make HTTP calls under the hood.
 */
@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
