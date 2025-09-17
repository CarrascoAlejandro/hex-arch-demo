package com.example.orders.infrastructure.adapter.out.persistence.repository;

import com.example.orders.infrastructure.adapter.out.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringOrderRepository extends JpaRepository<OrderEntity, String> {
    List<OrderEntity> findByCustomerIdOrderByCreatedAtDesc(String customerId);
}