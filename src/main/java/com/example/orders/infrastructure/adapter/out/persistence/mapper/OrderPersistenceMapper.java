package com.example.orders.infrastructure.adapter.out.persistence.mapper;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderItem;
import com.example.orders.infrastructure.adapter.out.persistence.entity.OrderEntity;
import com.example.orders.infrastructure.adapter.out.persistence.entity.OrderItemEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderPersistenceMapper {
    
    public OrderEntity toEntity(Order order) {
        OrderEntity entity = new OrderEntity(
            order.getId(),
            order.getCustomerId(),
            order.getStatus(),
            order.getCreatedAt()
        );
        
        List<OrderItemEntity> itemEntities = order.getItems().stream()
                .map(item -> {
                    OrderItemEntity itemEntity = new OrderItemEntity(
                        item.getProductId(),
                        item.getProductName(),
                        item.getPrice(),
                        item.getQuantity()
                    );
                    itemEntity.setOrder(entity);
                    return itemEntity;
                })
                .toList();
        
        entity.setItems(itemEntities);
        return entity;
    }
    
    public Order toDomain(OrderEntity entity) {
        List<OrderItem> items = entity.getItems().stream()
                .map(itemEntity -> new OrderItem(
                    itemEntity.getProductId(),
                    itemEntity.getProductName(),
                    itemEntity.getPrice(),
                    itemEntity.getQuantity()
                ))
                .toList();
        
        return new Order(
            entity.getId(),
            entity.getCustomerId(),
            items,
            entity.getStatus(),
            entity.getCreatedAt()
        );
    }
}