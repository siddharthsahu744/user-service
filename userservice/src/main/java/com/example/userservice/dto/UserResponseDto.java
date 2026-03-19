package com.example.userservice.dto;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;
@AllArgsConstructor
@Data
@Builder
public class UserResponseDto implements Serializable {
    @Id
    private Long id;
    private String name;
    private String email;
    private String status;
    private LocalDateTime createdAt;

}
