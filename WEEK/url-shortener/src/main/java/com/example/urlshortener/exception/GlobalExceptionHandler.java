package com.example.urlshortener.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(NoSuchElementException.class)
 public ResponseEntity<Map<String,String>> notFound(NoSuchElementException ex){
  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",ex.getMessage()));
 }
 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<Map<String,String>> badRequest(IllegalArgumentException ex){
  return ResponseEntity.badRequest().body(Map.of("error",ex.getMessage()));
 }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,String>> validation(MethodArgumentNotValidException ex){
  String message=ex.getBindingResult().getFieldErrors().stream().findFirst()
   .map(e->e.getField()+": "+e.getDefaultMessage()).orElse("Invalid request");
  return ResponseEntity.badRequest().body(Map.of("error",message));
 }
 @ExceptionHandler(org.springframework.security.authentication.BadCredentialsException.class)
 public ResponseEntity<Map<String,String>> unauthorized(Exception ex){
  return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","Invalid username or password"));
 }
}
