package com.movieticket.model;

import java.util.UUID;

public class User {
    private final String userId;
    private final String name;
    private final String email;
    private final String phone;

    public User(String name, String email, String phone) {
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "User{id='" + userId + "', name='" + name + "', email='" + email + "'}";
    }
}
