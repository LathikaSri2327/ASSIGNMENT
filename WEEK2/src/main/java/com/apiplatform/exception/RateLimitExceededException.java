package com.apiplatform.exception;

import org.springframework.http.HttpStatus;

public class RateLimitExceededException extends ApiPlatformException {

    public RateLimitExceededException(int limit, int windowSeconds) {
        super("Rate limit exceeded: " + limit + " requests per " + windowSeconds + " seconds",
                HttpStatus.TOO_MANY_REQUESTS);
    }
}
