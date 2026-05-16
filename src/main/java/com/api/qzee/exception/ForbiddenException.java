package com.api.qzee.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends ApiException{
    protected ForbiddenException(HttpStatus status, String code, String message) {
        super(status, code, message);
    }
}
