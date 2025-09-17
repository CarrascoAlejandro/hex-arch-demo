package com.example.orders.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;

public record OrderItemDto(
    String productId,
    String productName,
    BigDecimal price,
    int quantity
) {}