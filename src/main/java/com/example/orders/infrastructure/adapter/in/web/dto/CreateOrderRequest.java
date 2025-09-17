package com.example.orders.infrastructure.adapter.in.web.dto;

import java.util.List;

public record CreateOrderRequest(
    String customerId,
    List<OrderItemDto> items
) {}