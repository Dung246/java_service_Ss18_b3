package com.example.java_service_ss18_b3.repository;

import com.example.java_service_ss18_b3.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}