package com.api.qzee.util;

import com.api.qzee.dto.response.BaseResponse;
import com.api.qzee.dto.response.ErrorResponse;
import java.time.Instant;
import lombok.experimental.UtilityClass;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;

@UtilityClass
public class ResponseUtil {
    public static <T> BaseResponse<T> success(
            HttpStatus statusCode,
            String message,
            String code,
            T data) {
        return BaseResponse.<T>builder()
                .timestamp(Instant.now().toString())
                .status(statusCode.value())
                .success(true)
                .message(message)
                .code(code)
                .traceId(TraceIdUtil.getTraceId())
                .data(data)
                .build();
    }

    public static ErrorResponse error(
            HttpStatus status,
            String message,
            String code,
            String path,
            Object errors) {
        return ErrorResponse.builder()
                .timestamp(Instant.now().toString())
                .status(status.value())
                .success(false)
                .message(message)
                .code(code)
                .path(path)
                .traceId(TraceIdUtil.getTraceId())
                .errors(errors)
                .build();
    }
}