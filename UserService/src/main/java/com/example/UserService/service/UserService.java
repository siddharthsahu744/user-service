package com.example.UserService.service;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;

import java.time.LocalDateTime;
import java.util.List;

public interface UserService {

    UserResponseDto createUser(UserRequestDto request);

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserById(Long id);

    UserResponseDto updateUser(Long id, UserRequestDto request);

    void deleteUser(Long id);

    List<UserResponseDto> searchUsers(LocalDateTime createdAfter, String status);

    List<UserResponseDto> bulkCreate(List<UserRequestDto> users);
}