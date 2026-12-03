package com.example.urlshortener.dto;
import jakarta.validation.constraints.*;
public record UrlRequest(@NotBlank @Size(max=2048) String originalUrl) {}
