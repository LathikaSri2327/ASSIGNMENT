package com.apiplatform.controller;

import com.apiplatform.dto.request.CreateApiRequest;
import com.apiplatform.dto.request.UpdateApiRequest;
import com.apiplatform.dto.response.ApiResponse;
import com.apiplatform.service.ApiService;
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
@RequestMapping("/api/apis")
@RequiredArgsConstructor
@Tag(name = "API Management", description = "Create, update, delete, publish and unpublish APIs")
@SecurityRequirement(name = "bearerAuth")
public class ApiController {

    private final ApiService apiService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new API")
    public ResponseEntity<ApiResponse> createApi(
            @Valid @RequestBody CreateApiRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiService.createApi(request, userDetails.getUsername()));
    }

    @GetMapping
    @Operation(summary = "Get all APIs (published only for unauthenticated users)")
    public ResponseEntity<List<ApiResponse>> getAllApis(
            @RequestParam(defaultValue = "false") boolean all,
            @AuthenticationPrincipal UserDetails userDetails) {
        if (all && userDetails != null) {
            return ResponseEntity.ok(apiService.getAllApis());
        }
        return ResponseEntity.ok(apiService.getPublishedApis());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get API by ID")
    public ResponseEntity<ApiResponse> getApiById(@PathVariable Long id) {
        return ResponseEntity.ok(apiService.getApiById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update an API")
    public ResponseEntity<ApiResponse> updateApi(
            @PathVariable Long id,
            @Valid @RequestBody UpdateApiRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(apiService.updateApi(id, request, userDetails.getUsername()));
    }

    @PatchMapping("/{id}/publish")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Publish an API")
    public ResponseEntity<ApiResponse> publishApi(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(apiService.publishApi(id, userDetails.getUsername()));
    }

    @PatchMapping("/{id}/unpublish")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Unpublish an API")
    public ResponseEntity<ApiResponse> unpublishApi(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(apiService.unpublishApi(id, userDetails.getUsername()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete an API")
    public ResponseEntity<Void> deleteApi(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        apiService.deleteApi(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
}
