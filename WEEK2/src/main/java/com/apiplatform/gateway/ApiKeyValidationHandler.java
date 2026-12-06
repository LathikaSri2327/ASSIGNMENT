package com.apiplatform.gateway;

import com.apiplatform.entity.ApiKey;
import com.apiplatform.repository.ApiKeyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApiKeyValidationHandler extends GatewayHandler {

    private final ApiKeyRepository apiKeyRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    protected GatewayResponse process(GatewayRequest request) {
        String rawKey = request.getRawApiKey();

        if (rawKey == null || rawKey.isBlank()) {
            log.warn("Gateway: missing API key for api={}", request.getApiName());
            return GatewayResponse.error(401, "API key is required. Provide it via X-API-Key header");
        }

        if (rawKey.length() < 8) {
            return GatewayResponse.error(401, "Invalid API key format");
        }

        String prefix = rawKey.substring(0, 8);

        // Fetch candidates by prefix, then BCrypt-match to find the exact key
        List<ApiKey> candidates = apiKeyRepository.findByKeyPrefixWithDetails(prefix);
        ApiKey apiKey = candidates.stream()
                .filter(k -> passwordEncoder.matches(rawKey, k.getKeyHash()))
                .findFirst()
                .orElse(null);

        if (apiKey == null) {
            log.warn("Gateway: invalid API key prefix={}", prefix);
            return GatewayResponse.error(401, "Invalid API key");
        }

        if (!apiKey.isValid()) {
            log.warn("Gateway: API key is {} prefix={}", apiKey.getStatus(), prefix);
            return GatewayResponse.error(401, "API key is " + apiKey.getStatus().name().toLowerCase());
        }

        String requestedApiName  = request.getApiName();
        String subscribedApiName = apiKey.getSubscription().getApi().getName();

        if (!subscribedApiName.equals(requestedApiName)) {
            log.warn("Gateway: key prefix={} not authorized for api={}", prefix, requestedApiName);
            return GatewayResponse.error(403, "API key is not authorized for API: " + requestedApiName);
        }

        request.setResolvedApiKey(apiKey);
        request.setResolvedApi(apiKey.getSubscription().getApi());
        log.debug("Gateway: API key validated prefix={} api={}", prefix, requestedApiName);
        return null;
    }
}
