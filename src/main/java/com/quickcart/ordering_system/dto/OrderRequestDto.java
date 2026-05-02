package com.quickcart.ordering_system.dto;

import lombok.Data;

@Data
public class OrderRequestDto {
    private String productName;
    private int quantity;
}
