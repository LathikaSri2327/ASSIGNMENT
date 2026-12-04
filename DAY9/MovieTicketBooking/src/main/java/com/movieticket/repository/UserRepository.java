package com.movieticket.repository;

import com.movieticket.model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private final Map<String, User> store = new HashMap<>();

    public void save(User user) { store.put(user.getUserId(), user); }

    public Optional<User> findById(String userId) { return Optional.ofNullable(store.get(userId)); }

    public Optional<User> findByEmail(String email) {
        return store.values().stream().filter(u -> u.getEmail().equalsIgnoreCase(email)).findFirst();
    }
}
