package com.api.qzee.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaseResponse<T> {
    private String timestamp;
    private int status;
    private String traceId;
    private boolean success;
    private String message;
    private String code;
    private T data;
}
