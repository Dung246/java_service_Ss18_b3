package com.example.java_service_ss18_b3.repository;

import com.example.java_service_ss18_b3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}