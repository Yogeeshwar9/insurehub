package com.insurehub.common.exception;

import java.time.Instant;

public class ApiError {
    private final String code;
    private final String message;
    private final int status;
    private final Instant timestamp;
    private final String path;

    public ApiError(String code, String message, int status, Instant timestamp, String path) {
        this.code = code;
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
        this.path = path;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public int getStatus() {
        return status;
    }
}
