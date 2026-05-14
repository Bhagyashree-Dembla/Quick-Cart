package com.quickcart.ordering_system.controller;

import com.quickcart.ordering_system.dto.RegisterRequestDto;
import com.quickcart.ordering_system.dto.UserResponseDto;
import com.quickcart.ordering_system.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public UserResponseDto register(@Valid @RequestBody RegisterRequestDto request) {
        return service.register(request);
    }
}
