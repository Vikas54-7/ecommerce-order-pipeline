package com.fraud.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FraudApiApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(FraudApiApplication.class, args);
        System.out.println("✓ Fraud Detection API Started");
    }
}