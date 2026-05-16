package com.api.qzee.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends ApiException{
    protected ConflictException(HttpStatus status, String code, String message) {
        super(status, code, message);
    }
}
