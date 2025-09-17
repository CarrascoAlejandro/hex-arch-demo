package com.example.orders.infrastructure.adapter.in.web.dto;

import com.example.orders.domain.model.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
    String id,
    String customerId,
    List<OrderItemDto> items,
    OrderStatus status,
    BigDecimal totalAmount,
    LocalDateTime createdAt
) {}