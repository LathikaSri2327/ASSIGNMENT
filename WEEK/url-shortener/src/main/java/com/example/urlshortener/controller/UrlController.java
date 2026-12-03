package com.example.urlshortener.controller;
import com.example.urlshortener.dto.*;
import com.example.urlshortener.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController
public class UrlController {
 private final UrlService service;
 public UrlController(UrlService service){this.service=service;}
 @PostMapping("/api/urls")
 public ResponseEntity<UrlResponse> create(@Valid @RequestBody UrlRequest r,Authentication auth){
  return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r,auth.getName()));
 }
 @GetMapping("/api/urls")
 public List<UrlResponse> all(Authentication auth){return service.all(auth.getName());}
 @GetMapping("/api/urls/{id}")
 public UrlResponse one(@PathVariable Long id,Authentication auth){return service.one(id,auth.getName());}
 @PutMapping("/api/urls/{id}")
 public UrlResponse update(@PathVariable Long id,@Valid @RequestBody UrlRequest r,Authentication auth){
  return service.update(id,r,auth.getName());
 }
 @DeleteMapping("/api/urls/{id}")
 public ResponseEntity<Void> delete(@PathVariable Long id,Authentication auth){
  service.delete(id,auth.getName());return ResponseEntity.noContent().build();
 }
 @GetMapping("/{shortCode}")
 public ResponseEntity<Void> redirect(@PathVariable String shortCode){
  return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(service.original(shortCode))).build();
 }
}
