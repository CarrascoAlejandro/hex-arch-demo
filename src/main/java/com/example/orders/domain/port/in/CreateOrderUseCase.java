package com.example.orders.domain.port.in;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderItem;
import java.util.List;

public interface CreateOrderUseCase {
    Order createOrder(CreateOrderCommand command);
    
    record CreateOrderCommand(String customerId, List<OrderItem> items) {}
}