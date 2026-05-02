package com.quickcart.ordering_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponseDto {
    private Long id;
    private String productName;
    private int quantity;
}
