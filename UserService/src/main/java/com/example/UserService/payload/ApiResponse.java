package com.example.UserService.payload;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiResponse<T> {
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private T data;
    public static <T> ApiResponse<T> success(int status, String message, T data) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(status)
                .message(message)
                .data(data)
                .build();
    }

    /*
     * SUCCESS RESPONSE (Default 200 OK)
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return success(200, message, data);
    }

    /*
     * SUCCESS WITHOUT DATA
     */
    public static <T> ApiResponse<T> success(String message) {
        return success(200, message, null);
    }

    /*
     * ERROR RESPONSE (Custom Status)
     */
    public static <T> ApiResponse<T> error(int status, String message) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(status)
                .message(message)
                .data(null)
                .build();
    }


}
