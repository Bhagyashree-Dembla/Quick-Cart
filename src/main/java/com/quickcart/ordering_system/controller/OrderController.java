package com.quickcart.ordering_system.controller;

import com.quickcart.ordering_system.dto.OrderRequestDto;
import com.quickcart.ordering_system.dto.OrderResponseDto;
import com.quickcart.ordering_system.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponseDto create(@Valid @RequestBody OrderRequestDto request) {
        return service.createOrder(request);
    }

    @GetMapping
    public List<OrderResponseDto> getAll() {
        return service.getAllOrders();
    }
}
