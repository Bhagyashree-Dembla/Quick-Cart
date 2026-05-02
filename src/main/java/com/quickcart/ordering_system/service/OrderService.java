package com.quickcart.ordering_system.service;

import com.quickcart.ordering_system.dto.OrderRequestDto;
import com.quickcart.ordering_system.dto.OrderResponseDto;
import com.quickcart.ordering_system.entity.Order;
import com.quickcart.ordering_system.kafka.event.OrderCreatedEvent;
import com.quickcart.ordering_system.kafka.producer.OrderEventPublisher;
import com.quickcart.ordering_system.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final OrderEventPublisher orderEventPublisher;

    public OrderService(OrderRepository repo, OrderEventPublisher orderEventPublisher) {
        this.repo = repo;
        this.orderEventPublisher = orderEventPublisher;
    }

//    Create
    public OrderResponseDto createOrder(OrderRequestDto request) {
        Order order = new Order();
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        Order saved = repo.save(order);

        orderEventPublisher.publishOrderCreated(new OrderCreatedEvent(
                saved.getId(),
                saved.getProductName(),
                saved.getQuantity(),
                Instant.now()
        ));

        return new OrderResponseDto(
                saved.getId(),
                saved.getProductName(),
                saved.getQuantity()
        );
    }
//  Get All
    public List<OrderResponseDto> getAllOrders(){
        return repo.findAll().stream()
                .map(order -> new OrderResponseDto(
                        order.getId(),
                        order.getProductName(),
                        order.getQuantity()
                )).toList();
    }
}
