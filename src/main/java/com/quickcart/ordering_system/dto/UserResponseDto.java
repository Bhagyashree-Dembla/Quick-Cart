package com.quickcart.ordering_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String username;
}
