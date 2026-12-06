package com.apiplatform.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class AnalyticsResponse {

    private final long totalRequests;
    private final long successfulRequests;
    private final long failedRequests;
    private final double avgResponseTimeMs;
    private final long requestsLast24Hours;
    private final List<ApiUsageSummary> topApis;

    @Getter
    @Builder
    public static class ApiUsageSummary {
        private final Long apiId;
        private final String apiName;
        private final long requestCount;
    }
}
