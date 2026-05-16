package com.api.qzee.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends ApiException{
    protected BadRequestException(HttpStatus status, String code, String message) {
        super(status, code, message);
    }
}
