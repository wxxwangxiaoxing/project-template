package com.example.common;

public enum ResponseCode {

    SUCCESS(200, "success"),
    ERROR(500, "error"),

    PARAM_ERROR(400, "invalid parameter"),
    UNAUTHORIZED(401, "unauthorized"),
    FORBIDDEN(403, "forbidden"),
    NOT_FOUND(404, "not found"),

    LOGIN_ERROR(1001, "invalid username or password"),
    USER_EXIST(1002, "user already exists"),
    TOKEN_INVALID(1003, "invalid token"),
    TOKEN_EXPIRED(1004, "token expired"),
    PERMISSION_DENIED(1005, "permission denied");

    private int code;
    private String message;

    ResponseCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
