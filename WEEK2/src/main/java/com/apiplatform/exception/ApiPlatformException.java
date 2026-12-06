package com.apiplatform.exception;

import org.springframework.http.HttpStatus;

public class ApiPlatformException extends RuntimeException {

    private final HttpStatus status;

    public ApiPlatformException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
