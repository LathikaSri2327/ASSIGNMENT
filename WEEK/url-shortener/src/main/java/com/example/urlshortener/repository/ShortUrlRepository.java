package com.example.urlshortener.repository;
import com.example.urlshortener.entity.ShortUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ShortUrlRepository extends JpaRepository<ShortUrl,Long> {
 List<ShortUrl> findAllByUserIdOrderByCreatedAtDesc(Long userId);
 Optional<ShortUrl> findByIdAndUserId(Long id, Long userId);
 Optional<ShortUrl> findByShortCode(String shortCode);
 boolean existsByShortCode(String shortCode);
}
