package com.example.urlshortener.service;
import com.example.urlshortener.dto.*;
import com.example.urlshortener.entity.User;
import com.example.urlshortener.repository.UserRepository;
import com.example.urlshortener.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder;
 private final AuthenticationManager manager; private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,AuthenticationManager manager,JwtService jwt){
  this.users=users;this.encoder=encoder;this.manager=manager;this.jwt=jwt;
 }
 public AuthResponse register(RegisterRequest r){
  if(users.existsByUsername(r.username())) throw new IllegalArgumentException("Username already exists");
  User user=users.save(new User(r.username(),encoder.encode(r.password())));
  return new AuthResponse(jwt.generateToken(user.getUsername()),"Bearer",user.getUsername());
 }
 public AuthResponse login(LoginRequest r){
  manager.authenticate(new UsernamePasswordAuthenticationToken(r.username(),r.password()));
  return new AuthResponse(jwt.generateToken(r.username()),"Bearer",r.username());
 }
}
