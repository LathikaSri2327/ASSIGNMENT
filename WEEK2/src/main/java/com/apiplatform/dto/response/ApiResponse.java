package com.apiplatform.dto.response;

import com.apiplatform.enums.ApiStatus;
import com.apiplatform.enums.RateLimitAlgorithm;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class ApiResponse {

    private final Long id;
    private final String name;
    private final String description;
    private final String baseUrl;
    private final ApiStatus status;
    private final String ownerUsername;
    private final List<EndpointDto> endpoints;
    private final List<VersionDto> versions;
    private final RateLimitPolicyDto rateLimitPolicy;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    @Getter
    @Builder
    public static class EndpointDto {
        private final Long id;
        private final String path;
        private final String httpMethod;
        private final String description;
    }

    @Getter
    @Builder
    public static class VersionDto {
        private final Long id;
        private final String versionNumber;
        private final String changelog;
        private final LocalDateTime createdAt;
    }

    @Getter
    @Builder
    public static class RateLimitPolicyDto {
        private final Long id;
        private final RateLimitAlgorithm algorithm;
        private final int requestLimit;
        private final int windowSeconds;
    }
}
