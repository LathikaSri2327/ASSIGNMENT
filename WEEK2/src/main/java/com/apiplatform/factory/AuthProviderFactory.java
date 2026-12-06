package com.apiplatform.factory;

import com.apiplatform.enums.AuthType;

public interface AuthProviderFactory {

    AuthProvider getProvider(AuthType type);
}
