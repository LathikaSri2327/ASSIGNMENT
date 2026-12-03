package com.example.urlshortener.dto;
import java.time.LocalDateTime;
public record UrlResponse(Long id,String originalUrl,String shortUrl,String shortCode,LocalDateTime createdAt) {}
