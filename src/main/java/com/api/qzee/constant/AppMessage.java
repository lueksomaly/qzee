package com.api.qzee.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public final class AppMessage {
    public static final String SUCCESS = "Success";
    public static final String CREATED = "Created successfully";
    public static final String REQUEST_FAILED = "Request failed";
    public static final String VALIDATION_FAILED = "Request validation failed";
    public static final String BINDING_FAILED = "Request binding failed";
    public static final String MALFORMED_JSON = "Malformed JSON request";
    public static final String MISSING_PARAMETER = "Missing required request parameter";
    public static final String TYPE_MISMATCH = "Invalid parameter type";
    public static final String RESOURCE_NOT_FOUND = "Resource not found";
    public static final String ACCESS_DENIED = "Access denied";
    public static final String AUTHENTICATION_FAILED = "Authentication failed";
    public static final String UNEXPECTED_ERROR = "An unexpected error occurred";
}
