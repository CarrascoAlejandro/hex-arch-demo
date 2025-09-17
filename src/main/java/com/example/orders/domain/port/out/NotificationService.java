package com.example.orders.domain.port.out;

import com.example.orders.domain.model.Order;

public interface NotificationService {
    void sendOrderConfirmation(Order order);
    void sendShippingNotification(Order order);
}