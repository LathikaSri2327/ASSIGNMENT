package com.apiplatform.gateway;

import com.apiplatform.entity.Api;
import com.apiplatform.entity.ApiKey;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@Builder
public class GatewayRequest {

    private final String rawApiKey;
    private final String apiName;
    private final String subPath;
    private final String httpMethod;
    private final Map<String, String> headers;
    private final byte[] body;
    private final HttpServletRequest servletRequest;

    // Populated by handlers as the chain progresses
    private ApiKey resolvedApiKey;
    private Api    resolvedApi;
}
