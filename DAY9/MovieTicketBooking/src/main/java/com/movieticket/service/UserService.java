package com.movieticket.service;

import com.movieticket.model.User;
import com.movieticket.repository.UserRepository;

import java.util.Optional;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(String name, String email, String phone) {
        userRepository.findByEmail(email).ifPresent(u -> {
            throw new IllegalArgumentException("User already exists with email: " + email);
        });
        User user = new User(name, email, phone);
        userRepository.save(user);
        System.out.println("  Registered: " + user);
        return user;
    }

    public Optional<User> getUser(String userId) {
        return userRepository.findById(userId);
    }
}
