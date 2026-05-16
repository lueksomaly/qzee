package com.api.qzee.constant;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    QUEUE_CREATED(HttpStatus.CREATED, AppCode.CREATED, "Queue created successfully"),
    QUEUE_LIST(HttpStatus.OK, AppCode.SUCCESS, "Queue list retrieved successfully"),
    QUEUE_NOT_FOUND(HttpStatus.NOT_FOUND, AppCode.NOT_FOUND, "Queue not found"),
    QUEUE_ALREADY_EXISTS(HttpStatus.CONFLICT, AppCode.CONFLICT, "Queue already exists"),
    QUEUE_CLOSED(HttpStatus.BAD_REQUEST, AppCode.BAD_REQUEST, "Queue is already closed"),
    QUEUE_ACCESS_DENIED(HttpStatus.FORBIDDEN, AppCode.FORBIDDEN, "You are not allowed to access this queue");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
