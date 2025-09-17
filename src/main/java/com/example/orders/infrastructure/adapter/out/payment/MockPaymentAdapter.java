package com.example.orders.infrastructure.adapter.out.payment;

import com.example.orders.domain.port.out.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MockPaymentAdapter implements PaymentService {
    
    private static final Logger logger = LoggerFactory.getLogger(MockPaymentAdapter.class);

    @Override
    public boolean processPayment(String orderId, BigDecimal amount) {
        logger.info("💳 PAYMENT: Processing payment of ${} for order {}", amount, orderId);
        
        // Simulate payment processing delay
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
        
        // 90% success rate for demo purposes
        boolean success = Math.random() > 0.1;
        logger.info("💳 PAYMENT: {}", success ? "SUCCESS" : "FAILED");
        
        return success;
    }
}