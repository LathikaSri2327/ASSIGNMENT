package com.apiplatform.factory;

import com.apiplatform.enums.AuthType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtAuthProviderFactory implements AuthProviderFactory {

    private final JwtAuthProvider jwtAuthProvider;

    @Override
    public AuthProvider getProvider(AuthType type) {
        return switch (type) {
            case JWT -> jwtAuthProvider;
            case API_KEY -> throw new UnsupportedOperationException(
                    "API_KEY auth type is handled by the gateway chain, not the auth module");
        };
    }
}
