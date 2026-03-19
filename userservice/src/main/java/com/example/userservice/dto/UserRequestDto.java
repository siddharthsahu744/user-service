package com.example.userservice.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {
    @NotBlank(message = "Name cannot be empty")
    @Size(min = 2,max = 100)
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank
    private String email;

    @NotNull
    private String status;
}