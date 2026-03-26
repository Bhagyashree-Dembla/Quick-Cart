package com.quickcart.ordering_system.service;

import com.quickcart.ordering_system.entity.Order;
import com.quickcart.ordering_system.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public Order createOrder(Order order) {
        return repo.save(order);
    }

    public List<Order> getAllOrders(){
        return repo.findAll();
    }
}
