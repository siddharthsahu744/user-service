package com.example.UserService.service;

import com.example.UserService.dto.UserRequestDto;
import com.example.UserService.dto.UserResponseDto;

import com.example.UserService.entity.User;
import com.example.UserService.exception.RecourseNotFoundException;
import com.example.UserService.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    @Override
    public UserResponseDto createUser(UserRequestDto request) {

        log.info("Creating user {}", request.getEmail());

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .status(request.getStatus())
                .createdAt(LocalDateTime.now())
                .build();

        return mapToDto(userRepository.save(user));
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UserResponseDto getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RecourseNotFoundException("User not found"));

        return mapToDto(user);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RecourseNotFoundException("User not found"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setStatus(request.getStatus());

        return mapToDto(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new RecourseNotFoundException("User not found");
        }

        userRepository.deleteById(id);
    }

    @Override
    public List<UserResponseDto> searchUsers(LocalDateTime createdAfter, String status) {

        return userRepository.searchUsers(createdAfter, status)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<UserResponseDto> bulkCreate(List<UserRequestDto> users) {

        List<User> userList = users.stream()
                .map(req -> User.builder()
                        .name(req.getName())
                        .email(req.getEmail())
                        .status(req.getStatus())
                        .createdAt(LocalDateTime.now())
                        .build())
                .toList();

        return userRepository.saveAll(userList)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private UserResponseDto mapToDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }
}