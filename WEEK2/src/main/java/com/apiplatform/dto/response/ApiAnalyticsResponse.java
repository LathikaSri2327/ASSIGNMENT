package com.apiplatform.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiAnalyticsResponse {

    private final Long apiId;
    private final String apiName;
    private final long totalRequests;
    private final long successfulRequests;
    private final long failedRequests;
    private final double avgResponseTimeMs;
    private final long requestsLast24Hours;
    private final long requestsLast7Days;
}
