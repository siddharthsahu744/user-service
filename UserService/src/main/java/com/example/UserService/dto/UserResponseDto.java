package com.example.UserService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@Data
@Builder
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String status;
    private LocalDateTime createdAt;

}
