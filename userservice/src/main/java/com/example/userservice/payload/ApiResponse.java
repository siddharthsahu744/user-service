package com.example.userservice.payload;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiResponse<T> {
    private final LocalDateTime timestamp;
    private final int status;
    private final String message;
    private final T data;

    public static <T> ApiResponse<T> success(int status,String message,T data){
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(status)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(String message,T data){
        return success(200,message,data);
    }

    public static <T> ApiResponse<T> success(String message){
        return success(200,message,null);
    }

    public static <T> ApiResponse<T> error(int status,String message){
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(status)
                .message(message)
                .build();
    }
}