package com.quickcart.ordering_system.controller;

import com.quickcart.ordering_system.dto.OrderRequestDto;
import com.quickcart.ordering_system.dto.OrderResponseDto;
import com.quickcart.ordering_system.entity.Order;
import com.quickcart.ordering_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService service;

    @PostMapping
    public OrderResponseDto create(@RequestBody OrderRequestDto request) {
        return service.createOrder(request);
    }

    @GetMapping
    public List<OrderResponseDto> getAll() {
        return service.getAllOrders();
    }

    @GetMapping("/admin/orders")
    @PreAuthorize("hasRole('ADMIN')")
    public List<OrderResponseDto> getAllOrdersForAdmin() {
        return service.getAllOrders();
    }
}
