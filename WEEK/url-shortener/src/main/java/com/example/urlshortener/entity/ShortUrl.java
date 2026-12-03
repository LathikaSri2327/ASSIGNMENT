package com.example.urlshortener.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="short_urls")
public class ShortUrl {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="original_url", nullable=false, length=2048) private String originalUrl;
 @Column(name="short_code", nullable=false, unique=true, length=12) private String shortCode;
 @Column(name="created_at", nullable=false, updatable=false) private LocalDateTime createdAt;
 @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="user_id", nullable=false) private User user;
 protected ShortUrl() {}
 @PrePersist void onCreate(){if(createdAt==null) createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getOriginalUrl(){return originalUrl;} public void setOriginalUrl(String v){originalUrl=v;}
 public String getShortCode(){return shortCode;} public void setShortCode(String v){shortCode=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public User getUser(){return user;} public void setUser(User v){user=v;}
}
