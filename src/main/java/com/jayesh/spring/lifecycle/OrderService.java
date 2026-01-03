package com.jayesh.spring.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    public OrderService() {
        System.out.println("1️⃣ Constructor: OrderService created");
    }

    @PostConstruct
    public void init() {
        System.out.println("2️⃣ @PostConstruct called");
    }

    public void placeOrder() {   // 👈 METHOD NAME MUST MATCH
        System.out.println("📦 Order placed");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("3️⃣ @PreDestroy called");
    }
}