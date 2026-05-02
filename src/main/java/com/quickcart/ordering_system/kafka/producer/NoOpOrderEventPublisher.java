package com.quickcart.ordering_system.kafka.producer;

import com.quickcart.ordering_system.kafka.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(name = "app.kafka.enabled", havingValue = "false")
public class NoOpOrderEventPublisher implements OrderEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(NoOpOrderEventPublisher.class);

    @Override
    public void publishOrderCreated(OrderCreatedEvent event) {
        log.debug("Kafka disabled; skipped order created event for order {}", event.orderId());
    }
}
