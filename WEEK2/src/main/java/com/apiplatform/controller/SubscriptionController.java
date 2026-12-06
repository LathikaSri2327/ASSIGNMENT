package com.apiplatform.controller;

import com.apiplatform.dto.request.SubscriptionRequest;
import com.apiplatform.dto.response.ApiKeyResponse;
import com.apiplatform.dto.response.SubscriptionResponse;
import com.apiplatform.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
@PreAuthorize("hasRole('DEVELOPER')")
@Tag(name = "Subscriptions", description = "Subscribe to APIs and manage API keys")
@SecurityRequirement(name = "bearerAuth")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    @Operation(summary = "Subscribe to a published API and receive an API key")
    public ResponseEntity<SubscriptionResponse> subscribe(
            @Valid @RequestBody SubscriptionRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subscriptionService.subscribe(request, userDetails.getUsername()));
    }

    @GetMapping
    @Operation(summary = "Get all active subscriptions for the authenticated developer")
    public ResponseEntity<List<SubscriptionResponse>> getMySubscriptions(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(subscriptionService.getMySubscriptions(userDetails.getUsername()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Unsubscribe from an API and revoke the associated API key")
    public ResponseEntity<Void> unsubscribe(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        subscriptionService.unsubscribe(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/revoke-key")
    @Operation(summary = "Revoke the API key for a subscription")
    public ResponseEntity<Void> revokeApiKey(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        subscriptionService.revokeApiKey(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/regenerate-key")
    @Operation(summary = "Regenerate a new API key for a subscription")
    public ResponseEntity<ApiKeyResponse> regenerateApiKey(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(subscriptionService.regenerateApiKey(id, userDetails.getUsername()));
    }
}
