package com.example.orders.infrastructure.adapter.out.persistence;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.port.out.OrderRepository;
import com.example.orders.infrastructure.adapter.out.persistence.entity.OrderEntity;
import com.example.orders.infrastructure.adapter.out.persistence.mapper.OrderPersistenceMapper;
import com.example.orders.infrastructure.adapter.out.persistence.repository.SpringOrderRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderJpaAdapter implements OrderRepository {
    
    private final SpringOrderRepository springRepository;
    private final OrderPersistenceMapper mapper;
    
    public OrderJpaAdapter(SpringOrderRepository springRepository, OrderPersistenceMapper mapper) {
        this.springRepository = springRepository;
        this.mapper = mapper;
    }

    @Override
    public Order save(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        OrderEntity savedEntity = springRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Order> findById(String id) {
        return springRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Order> findAll() {
        return springRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Order> findByCustomerId(String customerId) {
        return springRepository.findByCustomerIdOrderByCreatedAtDesc(customerId).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(String id) {
        springRepository.deleteById(id);
    }
}