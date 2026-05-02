package com.quickcart.ordering_system.kafka.event;

import java.time.Instant;

public record OrderCreatedEvent(
        Long orderId,
        String productName,
        int quantity,
        Instant createdAt
) {
}
