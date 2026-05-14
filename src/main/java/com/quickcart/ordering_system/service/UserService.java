package com.quickcart.ordering_system.service;

import com.quickcart.ordering_system.dto.RegisterRequestDto;
import com.quickcart.ordering_system.dto.UserResponseDto;
import com.quickcart.ordering_system.entity.User;
import com.quickcart.ordering_system.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public UserResponseDto register(RegisterRequestDto request) {
        if (repo.findByUsername(request.username()).isPresent()) {
            throw new IllegalArgumentException("Username is already taken");
        }

        User user = new User();
        user.setUsername(request.username());
        user.setPassword(encoder.encode(request.password()));
        user.setRoles(Set.of("USER"));

        User saved = repo.save(user);

        return new UserResponseDto(saved.getId(), saved.getUsername());
    }
}
