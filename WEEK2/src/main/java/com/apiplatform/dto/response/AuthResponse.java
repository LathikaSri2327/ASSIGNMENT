package com.apiplatform.dto.response;

import com.apiplatform.enums.Role;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AuthResponse {

    private final String token;
    private final String tokenType;
    private final String username;
    private final String email;
    private final Role role;
}
