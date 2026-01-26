package com.fraud.api.controller;

import org.springframework.web.bind.annotation.*;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/fraud")
public class FraudCheckController {
    
    @PostMapping("/check")
    @CircuitBreaker(name = "fraudCheck", fallbackMethod = "fallbackFraudCheck")
    public Map<String, Object> checkTransaction(@RequestBody Map<String, Object> transaction) {
        Map<String, Object> response = new HashMap<>();
        response.put("transactionId", transaction.get("transactionId"));
        response.put("fraudScore", 35.5);
        response.put("riskLevel", "MEDIUM");
        response.put("recommendation", "VERIFY");
        response.put("processingTime", 87);
        return response;
    }
    
    public Map<String, Object> fallbackFraudCheck(Map<String, Object> transaction, Exception ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "Service temporarily unavailable");
        response.put("status", "FALLBACK");
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Fraud Detection API");
        return response;
    }
}