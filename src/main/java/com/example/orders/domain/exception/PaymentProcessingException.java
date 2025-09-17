package com.example.orders.domain.exception;

public class PaymentProcessingException extends RuntimeException {
    public PaymentProcessingException(String orderId) {
        super("Payment processing failed for order: " + orderId);
    }
}