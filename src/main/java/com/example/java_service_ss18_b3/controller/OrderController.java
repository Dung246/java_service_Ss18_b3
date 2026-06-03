package com.example.java_service_ss18_b3.controller;

import com.example.java_service_ss18_b3.dto.OrderRequest;

import com.example.java_service_ss18_b3.entity.Order;
import com.example.java_service_ss18_b3.entity.OrderStatus;

import com.example.java_service_ss18_b3.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(
            OrderService orderService
    ) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(
            @RequestBody OrderRequest request
    ) {
        return orderService.createOrder(request);
    }

    @GetMapping("/my")
    public List<Order> myOrders() {
        return orderService.myOrders();
    }

    @GetMapping("/all")
    public List<Order> allOrders() {
        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ) {
        return orderService.updateStatus(id, status);
    }
}