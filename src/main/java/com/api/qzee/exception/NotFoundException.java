package com.api.qzee.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends ApiException{
    protected NotFoundException(HttpStatus status, String code, String message) {
        super(status, code, message);
    }
}
