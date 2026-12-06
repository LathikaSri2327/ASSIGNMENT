package com.apiplatform.dto.response;

import com.apiplatform.enums.SubscriptionStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class SubscriptionResponse {

    private final Long id;
    private final Long apiId;
    private final String apiName;
    private final String developerUsername;
    private final SubscriptionStatus status;
    private final ApiKeyResponse apiKey;
    private final LocalDateTime createdAt;
}
