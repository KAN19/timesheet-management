package com.stevekiet.practice.timesheet.dto;

import lombok.Data;

@Data
public class BaseResponse<T> {
    private T data;
    private String message;
    private String errorCode;
    private boolean success;

    public BaseResponse() {
    }

    public BaseResponse(T data, String message, String errorCode, boolean success) {
        this.data = data;
        this.message = message;
        this.errorCode = errorCode;
        this.success = success;
    }

    public static <T> BaseResponse<T> success(T data, String message) {
        return new BaseResponse<>(data, message, null, true);
    }

    public static <T> BaseResponse<T> error(String message, String errorCode, boolean success) {
        return new BaseResponse<>(null, message, errorCode, false);
    }
}
