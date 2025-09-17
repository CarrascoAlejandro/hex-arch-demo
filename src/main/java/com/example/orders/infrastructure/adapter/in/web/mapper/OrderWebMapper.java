package com.example.orders.infrastructure.adapter.in.web.mapper;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderItem;
import com.example.orders.infrastructure.adapter.in.web.dto.OrderItemDto;
import com.example.orders.infrastructure.adapter.in.web.dto.OrderResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderWebMapper {
    
    public List<OrderItem> toDomainItems(List<OrderItemDto> dtos) {
        return dtos.stream()
                .map(this::toDomainItem)
                .toList();
    }
    
    private OrderItem toDomainItem(OrderItemDto dto) {
        return new OrderItem(
            dto.productId(),
            dto.productName(),
            dto.price(),
            dto.quantity()
        );
    }
    
    public OrderResponse toResponse(Order order) {
        return new OrderResponse(
            order.getId(),
            order.getCustomerId(),
            toResponseItems(order.getItems()),
            order.getStatus(),
            order.getTotalAmount(),
            order.getCreatedAt()
        );
    }
    
    private List<OrderItemDto> toResponseItems(List<OrderItem> items) {
        return items.stream()
                .map(this::toResponseItem)
                .toList();
    }
    
    private OrderItemDto toResponseItem(OrderItem item) {
        return new OrderItemDto(
            item.getProductId(),
            item.getProductName(),
            item.getPrice(),
            item.getQuantity()
        );
    }
}