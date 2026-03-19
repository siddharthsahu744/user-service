package com.example.userservice.controller;

import com.example.userservice.dto.UserRequestDto;
import com.example.userservice.dto.UserResponseDto;
import com.example.userservice.payload.ApiResponse;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
@Validated
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDto>> createUser(
            @Valid @RequestBody UserRequestDto request) {

        log.info("Creating user {}", request.getEmail());

        return ResponseEntity.ok(
                ApiResponse.success("User created",
                        userService.createUser(request))
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getAllUsers() {

        return ResponseEntity.ok(
                ApiResponse.success("Users fetched",
                        userService.getAllUsers())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserById(@PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.success("User fetched",
                        userService.getUserById(id))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDto request) {

        return ResponseEntity.ok(
                ApiResponse.success("User updated",
                        userService.updateUser(id, request))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                ApiResponse.success("User deleted", "Deleted successfully")
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> searchUsers(
            @RequestParam(required = false) LocalDateTime createdAfter,
            @RequestParam(required = false) String status) {

        return ResponseEntity.ok(
                ApiResponse.success("Search result",
                        userService.searchUsers(createdAfter, status))
        );
    }

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> bulkInsert(
            @Valid
            @Size(min = 1, max = 1000)
            @RequestBody List<UserRequestDto> users) {

        return ResponseEntity.ok(
                ApiResponse.success("Bulk insert success",
                        userService.bulkCreate(users))
        );
    }
    @GetMapping("/users/page")
    public ResponseEntity<ApiResponse<Page<UserResponseDto>>> getUsers(Pageable pageable){

        return ResponseEntity.ok(
                ApiResponse.success("Users fetched",
                        userService.getUsers(pageable))
        );
    }
}