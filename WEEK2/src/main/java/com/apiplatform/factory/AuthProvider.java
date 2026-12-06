package com.apiplatform.factory;

import com.apiplatform.dto.request.LoginRequest;
import com.apiplatform.dto.response.AuthResponse;

public interface AuthProvider {

    AuthResponse authenticate(LoginRequest request);
}
