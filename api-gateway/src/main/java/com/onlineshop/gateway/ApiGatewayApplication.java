package com.onlineshop.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API Gateway — the single entry point for ALL client requests.
 *
 * HOW IT WORKS:
 * 1. A client sends a request to http://localhost:8080/api/products
 * 2. The gateway checks its route configuration (see application.yml)
 * 3. It finds: "/api/products/**" → forward to "product-service"
 * 4. It asks Eureka: "Where is 'product-service'?" → gets back http://192.168.x.x:8081
 * 5. It forwards the request there and returns the response to the client
 *
 * WHY USE A GATEWAY?
 * - Clients only need ONE URL (the gateway), not one per microservice
 * - Central place to add security (JWT auth), rate limiting, logging
 * - Can load-balance across multiple instances of the same service
 * - Hides internal architecture from the outside world
 *
 * NOTE: Unlike a regular Spring MVC app, the Gateway uses Spring WebFlux
 * (reactive, non-blocking). That's why you won't see spring-boot-starter-web here.
 */
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
