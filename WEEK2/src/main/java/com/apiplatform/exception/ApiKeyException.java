package com.apiplatform.exception;

import org.springframework.http.HttpStatus;

public class ApiKeyException extends ApiPlatformException {

    public ApiKeyException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }
}
