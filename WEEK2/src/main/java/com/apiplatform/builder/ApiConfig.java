package com.apiplatform.builder;

import com.apiplatform.enums.RateLimitAlgorithm;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
public final class ApiConfig {

    private final String name;
    private final String description;
    private final String baseUrl;
    private final RateLimitAlgorithm rateLimitAlgorithm;
    private final int requestLimit;
    private final int windowSeconds;
    private final List<String> endpointPaths;

    private ApiConfig(Builder builder) {
        this.name = builder.name;
        this.description = builder.description;
        this.baseUrl = builder.baseUrl;
        this.rateLimitAlgorithm = builder.rateLimitAlgorithm;
        this.requestLimit = builder.requestLimit;
        this.windowSeconds = builder.windowSeconds;
        this.endpointPaths = Collections.unmodifiableList(new ArrayList<>(builder.endpointPaths));
    }

    public static Builder builder(String name, String baseUrl) {
        return new Builder(name, baseUrl);
    }

    public static final class Builder {

        private final String name;
        private final String baseUrl;
        private String description = "";
        private RateLimitAlgorithm rateLimitAlgorithm = RateLimitAlgorithm.FIXED_WINDOW;
        private int requestLimit = 100;
        private int windowSeconds = 60;
        private final List<String> endpointPaths = new ArrayList<>();

        private Builder(String name, String baseUrl) {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("API name is required");
            if (baseUrl == null || baseUrl.isBlank()) throw new IllegalArgumentException("Base URL is required");
            this.name = name;
            this.baseUrl = baseUrl;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder rateLimitAlgorithm(RateLimitAlgorithm algorithm) {
            this.rateLimitAlgorithm = algorithm;
            return this;
        }

        public Builder requestLimit(int requestLimit) {
            if (requestLimit < 1) throw new IllegalArgumentException("Request limit must be positive");
            this.requestLimit = requestLimit;
            return this;
        }

        public Builder windowSeconds(int windowSeconds) {
            if (windowSeconds < 1) throw new IllegalArgumentException("Window seconds must be positive");
            this.windowSeconds = windowSeconds;
            return this;
        }

        public Builder endpoint(String path) {
            this.endpointPaths.add(path);
            return this;
        }

        public ApiConfig build() {
            return new ApiConfig(this);
        }
    }
}
