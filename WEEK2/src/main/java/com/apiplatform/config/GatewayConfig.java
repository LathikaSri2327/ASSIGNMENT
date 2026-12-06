package com.apiplatform.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final long timeoutMs;
    private final int maxRedirects;

    public GatewayConfig(
            @Value("${gateway.timeout-ms}") long timeoutMs,
            @Value("${gateway.max-redirects}") int maxRedirects) {
        this.timeoutMs = timeoutMs;
        this.maxRedirects = maxRedirects;
    }

    public long getTimeoutMs() {
        return timeoutMs;
    }

    public int getMaxRedirects() {
        return maxRedirects;
    }
}
