package com.api.qzee.config;

public final class PathConfig {

    public static final String API_V1 = "/api/v1";
    public static final String QUEUES = "/queues";
    public static final String QUEUES_API = API_V1 + QUEUES;
    public static final String AUTH = API_V1 + "/auth";
    public static final String PUBLIC = API_V1 + "/public";

    public static final String[] PUBLIC_PATHS = {
            "/",
            "/error",
            QUEUES_API,
            QUEUES_API + "/**",
            AUTH + "/**",
            PUBLIC + "/**",
            "/swagger-ui/**",
            "/v3/api-docs/**"
    };

    private PathConfig() {
    }
}

