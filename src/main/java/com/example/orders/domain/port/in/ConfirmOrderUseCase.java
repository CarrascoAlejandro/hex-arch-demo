package com.example.orders.domain.port.in;

import com.example.orders.domain.model.Order;

public interface ConfirmOrderUseCase {
    Order confirmOrder(ConfirmOrderCommand command);
    
    record ConfirmOrderCommand(String orderId) {}
}