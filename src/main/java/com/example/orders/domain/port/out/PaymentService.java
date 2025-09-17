package com.example.orders.domain.port.out;

import java.math.BigDecimal;

public interface PaymentService {
    boolean processPayment(String orderId, BigDecimal amount);
}