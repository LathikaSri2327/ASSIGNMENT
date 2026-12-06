package com.apiplatform.controller;

import com.apiplatform.gateway.*;
import com.apiplatform.observer.ApiEvent;
import com.apiplatform.observer.ApiEventPublisher;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/gateway")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Gateway", description = "API Gateway — routes requests to backend services")
public class GatewayController {

    private final ApiKeyValidationHandler apiKeyValidationHandler;
    private final RateLimitHandler        rateLimitHandler;
    private final RoutingHandler          routingHandler;
    private final ApiEventPublisher       apiEventPublisher;

    @RequestMapping("/{apiName}/**")
    @Operation(summary = "Forward a request through the API gateway")
    public ResponseEntity<String> gateway(
            @PathVariable String apiName,
            @RequestHeader(value = "X-API-Key", required = false) String apiKey,
            HttpServletRequest servletRequest) throws IOException {

        long start = System.currentTimeMillis();

        // Build chain: ApiKeyValidation → RateLimit → Routing
        apiKeyValidationHandler.setNext(rateLimitHandler);
        rateLimitHandler.setNext(routingHandler);

        String subPath = extractSubPath(servletRequest, apiName);
        byte[] body    = servletRequest.getInputStream().readAllBytes();

        GatewayRequest gatewayRequest = GatewayRequest.builder()
                .rawApiKey(apiKey)
                .apiName(apiName)
                .subPath(subPath)
                .httpMethod(servletRequest.getMethod())
                .headers(extractHeaders(servletRequest))
                .body(body.length > 0 ? body : null)
                .servletRequest(servletRequest)
                .build();

        GatewayResponse gatewayResponse = apiKeyValidationHandler.handle(gatewayRequest);
        long elapsed = System.currentTimeMillis() - start;

        publishEvent(gatewayRequest, gatewayResponse, elapsed);

        return ResponseEntity
                .status(gatewayResponse.getStatusCode())
                .body(gatewayResponse.getBody());
    }

    private void publishEvent(GatewayRequest request, GatewayResponse response, long elapsed) {
        if (request.getResolvedApi() == null) return;

        ApiEvent event = ApiEvent.builder()
                .apiId(request.getResolvedApi().getId())
                .apiKeyPrefix(request.getResolvedApiKey() != null
                        ? request.getResolvedApiKey().getKeyPrefix() : null)
                .httpMethod(request.getHttpMethod())
                .endpointPath(request.getSubPath())
                .statusCode(response.getStatusCode())
                .responseTimeMs(elapsed)
                .errorMessage(response.getErrorMessage())
                .timestamp(LocalDateTime.now())
                .build();

        apiEventPublisher.publish(event);
    }

    private String extractSubPath(HttpServletRequest request, String apiName) {
        String fullPath = request.getRequestURI();
        String prefix   = "/gateway/" + apiName;
        return fullPath.startsWith(prefix) ? fullPath.substring(prefix.length()) : "";
    }

    private Map<String, String> extractHeaders(HttpServletRequest request) {
        return Collections.list(request.getHeaderNames()).stream()
                .collect(Collectors.toMap(
                        name -> name,
                        request::getHeader,
                        (a, b) -> a));
    }
}
