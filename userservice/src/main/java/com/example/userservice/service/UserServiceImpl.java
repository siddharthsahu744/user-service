package com.example.userservice.service;

import com.example.userservice.dto.UserRequestDto;
import com.example.userservice.dto.UserResponseDto;
import com.example.userservice.entity.User;
import com.example.userservice.exception.RecourseNotFoundException;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.repository.UserRepository;

import jakarta.transaction.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private static final String USER_NOT_FOUND_WITH_ID = "User not found with id: ";

    // ================= CREATE USER =================

    @Override
    public UserResponseDto createUser(UserRequestDto request) {

        log.info("Creating user {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = userMapper.toEntity(request);
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        return userMapper.toDto(savedUser);
    }

    // ================= GET ALL USERS =================

    @Override
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    // ================= GET USER BY ID (CACHEABLE) =================

    @Override
    @Cacheable(value = "users", key = "#id")
    public UserResponseDto getUserById(Long id) {

        log.info("Fetching user from DATABASE with id {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RecourseNotFoundException(USER_NOT_FOUND_WITH_ID + id));

        return userMapper.toDto(user);
    }

    // ================= UPDATE USER (CACHE PUT) =================

    @Override
    @CachePut(value = "users", key = "#id")
    public UserResponseDto updateUser(Long id, UserRequestDto request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RecourseNotFoundException(USER_NOT_FOUND_WITH_ID + id));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setStatus(request.getStatus());

        User updatedUser = userRepository.save(user);

        return userMapper.toDto(updatedUser);
    }

    // ================= DELETE USER (CACHE EVICT) =================

    @Override
    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RecourseNotFoundException(USER_NOT_FOUND_WITH_ID + id));

        userRepository.delete(user);
    }

    // ================= PAGINATION =================

    @Override
    public Page<UserResponseDto> getUsers(Pageable pageable) {

        return userRepository.findAll(pageable)
                .map(userMapper::toDto);
    }

    // ================= SEARCH USERS =================

    @Override
    public List<UserResponseDto> searchUsers(LocalDateTime createdAfter, String status) {

        log.info("Searching users created after {} with status {}", createdAfter, status);

        return userRepository.findAll()
                .stream()
                .filter(user ->
                        (createdAfter == null || user.getCreatedAt().isAfter(createdAfter)) &&
                                (status == null || user.getStatus().equalsIgnoreCase(status))
                )
                .map(userMapper::toDto)
                .toList();
    }

    // ================= BULK CREATE =================

    @Override
    public List<UserResponseDto> bulkCreate(List<UserRequestDto> users) {

        log.info("Bulk creating {} users", users.size());

        List<User> userEntities = users.stream()
                .map(userMapper::toEntity)
                .peek(user -> user.setCreatedAt(LocalDateTime.now()))
                .toList();

        List<User> savedUsers = userRepository.saveAll(userEntities);

        return savedUsers.stream()
                .map(userMapper::toDto)
                .toList();
    }
}