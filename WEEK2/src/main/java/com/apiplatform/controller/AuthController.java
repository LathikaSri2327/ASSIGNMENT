package com.apiplatform.controller;

import com.apiplatform.dto.request.LoginRequest;
import com.apiplatform.dto.request.RegisterRequest;
import com.apiplatform.dto.response.AuthResponse;
import com.apiplatform.enums.AuthType;
import com.apiplatform.factory.AuthProviderFactory;
import com.apiplatform.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Register and login endpoints")
public class AuthController {

    private final UserService userService;
    private final AuthProviderFactory authProviderFactory;

    @PostMapping("/register")
    @Operation(summary = "Register a new developer account")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(request));
    }

    @PostMapping("/login")
    @Operation(summary = "Login and receive a JWT token")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authProviderFactory.getProvider(AuthType.JWT).authenticate(request);
        return ResponseEntity.ok(response);
    }
}
