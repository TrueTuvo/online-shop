package com.onlineshop.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Discovery Server — the "phone book" of our microservices.
 *
 * HOW IT WORKS:
 * 1. Each microservice (Product Service, Order Service, etc.) registers itself
 *    here on startup, providing its name and network address.
 * 2. When one service needs to call another (e.g., Order → Product), it asks
 *    Eureka: "Where is 'product-service'?" and gets back the address.
 * 3. This means services don't need hard-coded URLs — they discover each other
 *    dynamically. This is called SERVICE DISCOVERY.
 *
 * WHY IT MATTERS:
 * - In the cloud, service instances come and go (scaling up/down, crashes, deployments).
 * - Hard-coding URLs would break every time an instance changes.
 * - Eureka keeps a live registry of all healthy instances.
 *
 * ANNOTATION BREAKDOWN:
 * @SpringBootApplication — combines @Configuration + @EnableAutoConfiguration + @ComponentScan
 * @EnableEurekaServer    — turns this Spring Boot app into a Eureka registry server
 */
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServerApplication.class, args);
    }
}
