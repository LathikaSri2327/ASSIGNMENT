package com.apiplatform.exception;

import org.springframework.http.HttpStatus;

public class DuplicateResourceException extends ApiPlatformException {

    public DuplicateResourceException(String resource, String field, String value) {
        super(resource + " already exists with " + field + ": " + value, HttpStatus.CONFLICT);
    }
}
