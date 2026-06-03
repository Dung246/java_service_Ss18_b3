package com.example.java_service_ss18_b3.service;

import com.example.java_service_ss18_b3.dto.*;

import com.example.java_service_ss18_b3.entity.*;

import com.example.java_service_ss18_b3.repository.*;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(
            OrderRepository orderRepository,
            ProductRepository productRepository,
            UserRepository userRepository
    ) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public Order createOrder(OrderRequest request) {

        String username =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user =
                userRepository.findByUsername(username)
                        .orElseThrow();

        Order order = new Order();

        order.setCreatedDate(LocalDateTime.now());

        order.setStatus(OrderStatus.PENDING);

        order.setUser(user);

        List<OrderItem> orderItems =
                new ArrayList<>();

        double total = 0;

        for (OrderItemRequest item :
                request.getItems()) {

            Product product =
                    productRepository.findById(
                                    item.getProductId())
                            .orElseThrow();

            OrderItem orderItem =
                    new OrderItem();

            orderItem.setOrder(order);

            orderItem.setProduct(product);

            orderItem.setQuantity(
                    item.getQuantity());

            orderItem.setPriceBuy(
                    product.getPrice());

            total += product.getPrice()
                    * item.getQuantity();

            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);

        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    public List<Order> myOrders() {

        String username =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user =
                userRepository.findByUsername(username)
                        .orElseThrow();

        return orderRepository.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(
            Long id,
            OrderStatus status
    ) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}