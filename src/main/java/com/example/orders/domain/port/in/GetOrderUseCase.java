package com.example.orders.domain.port.in;

import com.example.orders.domain.model.Order;
import java.util.List;
import java.util.Optional;

public interface GetOrderUseCase {
    Optional<Order> getOrder(GetOrderQuery query);
    List<Order> getAllOrders(GetAllOrdersQuery query);
    
    record GetOrderQuery(String orderId) {}
    record GetAllOrdersQuery(Optional<String> customerId) {}
}