package com.apiplatform.dto.response;

import com.apiplatform.enums.ApiKeyStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiKeyResponse {

    private final Long id;
    private final String keyPrefix;
    private final String rawKey;
    private final ApiKeyStatus status;
    private final LocalDateTime expiresAt;
    private final LocalDateTime createdAt;
}
