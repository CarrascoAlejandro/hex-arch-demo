package com.example.orders.infrastructure.adapter.out.notification;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.port.out.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationAdapter implements NotificationService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailNotificationAdapter.class);

    @Override
    @Async
    public void sendOrderConfirmation(Order order) {
        logger.info("📧 EMAIL: Sending order confirmation for order {} to customer {}", 
                   order.getId(), order.getCustomerId());
        logger.info("   Total Amount: ${}", order.getTotalAmount());
        
        // In real implementation: integrate with email service
    }

    @Override
    @Async
    public void sendShippingNotification(Order order) {
        logger.info("📧 EMAIL: Sending shipping notification for order {} to customer {}", 
                   order.getId(), order.getCustomerId());
        
        // In real implementation: integrate with email service
    }
}