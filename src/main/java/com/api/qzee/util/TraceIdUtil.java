package com.api.qzee.util;

import lombok.experimental.UtilityClass;
import org.slf4j.MDC;

import java.security.SecureRandom;
import java.util.HexFormat;

@UtilityClass
public class TraceIdUtil {

    public static final String TRACE_ID = "traceId";
    public static final String TRACE_ID_HEADER = "X-Trace-Id";

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    public static String getTraceId() {
        return MDC.get(TRACE_ID);
    }

    public static String generateTraceId() {
        byte[] bytes = new byte[16];
        SECURE_RANDOM.nextBytes(bytes);
        return HexFormat.of().formatHex(bytes);
    }
}