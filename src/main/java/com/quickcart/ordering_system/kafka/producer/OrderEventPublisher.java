package com.quickcart.ordering_system.kafka.producer;

import com.quickcart.ordering_system.kafka.event.OrderCreatedEvent;

public interface OrderEventPublisher {

    void publishOrderCreated(OrderCreatedEvent event);
}
