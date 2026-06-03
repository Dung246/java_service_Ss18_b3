package com.example.java_service_ss18_b3.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    private List<OrderItemRequest> items;
}