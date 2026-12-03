package com.example.urlshortener.dto;
import jakarta.validation.constraints.*;
public record RegisterRequest(@NotBlank @Size(min=3,max=100) String username,
 @NotBlank @Size(min=8,max=72) String password) {}
