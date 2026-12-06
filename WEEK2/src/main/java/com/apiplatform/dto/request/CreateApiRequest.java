package com.apiplatform.dto.request;

import com.apiplatform.enums.RateLimitAlgorithm;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class CreateApiRequest {

    @NotBlank(message = "API name is required")
    @Size(max = 100, message = "API name must not exceed 100 characters")
    private String name;

    private String description;

    @NotBlank(message = "Base URL is required")
    @Size(max = 500, message = "Base URL must not exceed 500 characters")
    private String baseUrl;

    @Valid
    private List<EndpointDto> endpoints = new ArrayList<>();

    @Valid
    private RateLimitPolicyDto rateLimitPolicy;

    @Valid
    private VersionDto initialVersion;

    @Getter
    @Setter
    public static class EndpointDto {

        @NotBlank(message = "Endpoint path is required")
        private String path;

        @NotBlank(message = "HTTP method is required")
        @Pattern(regexp = "GET|POST|PUT|PATCH|DELETE", message = "Invalid HTTP method")
        private String httpMethod;

        private String description;
    }

    @Getter
    @Setter
    public static class RateLimitPolicyDto {

        private RateLimitAlgorithm algorithm = RateLimitAlgorithm.FIXED_WINDOW;

        @Min(value = 1, message = "Request limit must be at least 1")
        private int requestLimit = 100;

        @Min(value = 1, message = "Window seconds must be at least 1")
        private int windowSeconds = 60;
    }

    @Getter
    @Setter
    public static class VersionDto {

        @NotBlank(message = "Version number is required")
        private String versionNumber;

        private String changelog;
    }
}
