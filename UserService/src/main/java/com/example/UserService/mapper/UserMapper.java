package com.example.UserService.mapper;

import com.example.UserService.dto.UserRequestDto;

import com.example.UserService.dto.UserResponseDto;
import com.example.UserService.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Component
public class UserMapper {

    public User toEntity(UserRequestDto dto){
            return User.builder()
                    .name(dto.getName())
                    .email(dto.getEmail())
                    .status(dto.getStatus())
                    .createdAt(java.time.LocalDateTime.now())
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