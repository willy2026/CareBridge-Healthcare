package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<ApiResponseDTO<Map<String, String>>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "CareBridge Hospital Management System");
        health.put("version", "1.0.0");

        return ResponseEntity.ok(ApiResponseDTO.<Map<String, String>>builder()
                .success(true)
                .message("Service is healthy")
                .data(health)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/version")
    public ResponseEntity<ApiResponseDTO<Map<String, String>>> version() {
        Map<String, String> versionInfo = new HashMap<>();
        versionInfo.put("version", "1.0.0");
        versionInfo.put("name", "CareBridge Healthcare System");
        versionInfo.put("releaseDate", "December 2026");

        return ResponseEntity.ok(ApiResponseDTO.<Map<String, String>>builder()
                .success(true)
                .message("Version information retrieved successfully")
                .data(versionInfo)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
