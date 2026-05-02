package com.quickcart.ordering_system.service;

import com.quickcart.ordering_system.dto.RegisterRequestDto;
import com.quickcart.ordering_system.dto.UserResponseDto;
import com.quickcart.ordering_system.entity.User;
import com.quickcart.ordering_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    public UserResponseDto register(RegisterRequestDto request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRoles(Set.of("USER"));

        User saved = repo.save(user);

        return new UserResponseDto(saved.getId(), saved.getUsername());
    }
}
