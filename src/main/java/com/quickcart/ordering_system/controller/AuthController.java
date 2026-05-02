package com.quickcart.ordering_system.controller;

import com.quickcart.ordering_system.dto.RegisterRequestDto;
import com.quickcart.ordering_system.dto.UserResponseDto;
import com.quickcart.ordering_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public UserResponseDto register(@RequestBody RegisterRequestDto request) {
        return service.register(request);
    }
}
