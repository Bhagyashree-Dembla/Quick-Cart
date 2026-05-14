package com.quickcart.ordering_system.dto;

public record OrderResponseDto(
        Long id,
        String productName,
        int quantity
) {
}
