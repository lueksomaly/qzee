package com.api.qzee.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends ApiException{
    protected UnauthorizedException(HttpStatus status, String code, String message) {
        super(status, code, message);
    }
}
