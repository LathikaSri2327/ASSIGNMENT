package com.apiplatform.controller;

import com.apiplatform.dto.response.AnalyticsResponse;
import com.apiplatform.dto.response.ApiAnalyticsResponse;
import com.apiplatform.entity.ApiRequestLog;
import com.apiplatform.repository.ApiRequestLogRepository;
import com.apiplatform.service.MonitoringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Monitoring", description = "API usage analytics and request logs")
@SecurityRequirement(name = "bearerAuth")
public class MonitoringController {

    private final MonitoringService monitoringService;
    private final ApiRequestLogRepository logRepository;

    @GetMapping("/analytics/overview")
    @Operation(summary = "Get platform-wide analytics overview")
    public ResponseEntity<AnalyticsResponse> getOverview() {
        return ResponseEntity.ok(monitoringService.getOverview());
    }

    @GetMapping("/analytics/{apiId}")
    @Operation(summary = "Get analytics for a specific API")
    public ResponseEntity<ApiAnalyticsResponse> getApiAnalytics(@PathVariable Long apiId) {
        return ResponseEntity.ok(monitoringService.getApiAnalytics(apiId));
    }

    @GetMapping("/logs")
    @Operation(summary = "Get paginated request logs")
    public ResponseEntity<Page<ApiRequestLog>> getLogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) Long apiId) {

        PageRequest pageable = PageRequest.of(page, size, Sort.by("timestamp").descending());

        if (apiId != null) {
            return ResponseEntity.ok(logRepository.findByApiIdOrderByTimestampDesc(apiId, pageable));
        }
        return ResponseEntity.ok(logRepository.findAllByOrderByTimestampDesc(pageable));
    }
}
