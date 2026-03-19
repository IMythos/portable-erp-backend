package com.poglotech.poglotech_erp.shared.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private final boolean success;
    private final String message;
    private final T data;
    private final ApiError apiError;
    private final LocalDateTime timestamp;

    public ApiResponse(final boolean success, String message, T data, ApiError apiError) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.apiError = apiError;
        this.timestamp = LocalDateTime.now();
    }

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "OK", data, null);
    }

    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, data, null);
    }

    public static <T> ApiResponse<T> created(T data) {
        return new ApiResponse<>(true, "Created successfully", data, null);
    }

    public static ApiResponse<Void> NoContent(String message) {
        return new ApiResponse<>(true, "No content", null, null);
    }

    public static <T> ApiResponse<T> error(ApiError error) {
        return new ApiResponse<>(false, error.getMessage(), null, error);
    }
}
