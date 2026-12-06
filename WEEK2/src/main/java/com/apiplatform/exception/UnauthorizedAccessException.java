package com.apiplatform.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedAccessException extends ApiPlatformException {

    public UnauthorizedAccessException(String message) {
        super(message, HttpStatus.FORBIDDEN);
    }
}
