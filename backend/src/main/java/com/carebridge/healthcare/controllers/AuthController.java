package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.LoginRequestDTO;
import com.carebridge.healthcare.dto.LoginResponseDTO;
import com.carebridge.healthcare.dto.RefreshTokenDTO;
import com.carebridge.healthcare.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> login(@RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = authService.login(loginRequest);
        return ResponseEntity.ok(ApiResponseDTO.<LoginResponseDTO>builder()
                .success(true)
                .message("Login successful")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> refreshToken(@RequestBody RefreshTokenDTO refreshTokenRequest) {
        LoginResponseDTO response = authService.refreshToken(refreshTokenRequest.getRefreshToken());
        return ResponseEntity.ok(ApiResponseDTO.<LoginResponseDTO>builder()
                .success(true)
                .message("Token refreshed successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
