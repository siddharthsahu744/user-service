package com.example.userservice.mapper;

import com.example.userservice.dto.UserRequestDto;

import com.example.userservice.dto.UserResponseDto;
import com.example.userservice.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Component
public class UserMapper {

    public User toEntity(UserRequestDto dto){
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .status(dto.getStatus())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public UserResponseDto toDto(User user){

        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .status(user.getStatus())
                .createdAt(user.getCreatedAt())
                .build();
    }
}