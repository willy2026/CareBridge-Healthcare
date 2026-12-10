package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.UserDTO;
import com.carebridge.healthcare.entities.User;
import com.carebridge.healthcare.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<UserDTO>> createUser(
            @RequestBody UserDTO userDTO,
            @RequestParam String password) {
        UserDTO createdUser = userService.createUser(userDTO, password);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<UserDTO>builder()
                        .success(true)
                        .message("User created successfully")
                        .data(createdUser)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<UserDTO>> getUserById(@PathVariable String id) {
        UserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponseDTO.<UserDTO>builder()
                .success(true)
                .message("User retrieved successfully")
                .data(user)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<UserDTO>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<UserDTO> users = userService.getAllUsers(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<UserDTO>>builder()
                .success(true)
                .message("Users retrieved successfully")
                .data(users)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<ApiResponseDTO<Page<UserDTO>>> getUsersByRole(
            @PathVariable User.UserRole role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<UserDTO> users = userService.getUsersByRole(role, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<UserDTO>>builder()
                .success(true)
                .message("Users retrieved successfully")
                .data(users)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<UserDTO>> updateUser(
            @PathVariable String id,
            @RequestBody UserDTO userDTO) {
        UserDTO updatedUser = userService.updateUser(id, userDTO);
        return ResponseEntity.ok(ApiResponseDTO.<UserDTO>builder()
                .success(true)
                .message("User updated successfully")
                .data(updatedUser)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponseDTO<Void>> deactivateUser(@PathVariable String id) {
        userService.deactivateUser(id);
        return ResponseEntity.ok(ApiResponseDTO.<Void>builder()
                .success(true)
                .message("User deactivated successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<ApiResponseDTO<Void>> activateUser(@PathVariable String id) {
        userService.activateUser(id);
        return ResponseEntity.ok(ApiResponseDTO.<Void>builder()
                .success(true)
                .message("User activated successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
