package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.DashboardStatsDTO;
import com.carebridge.healthcare.services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public ResponseEntity<ApiResponseDTO<DashboardStatsDTO>> getDashboardStats() {
        DashboardStatsDTO stats = dashboardService.getDashboardStats();
        return ResponseEntity.ok(ApiResponseDTO.<DashboardStatsDTO>builder()
                .success(true)
                .message("Dashboard statistics retrieved successfully")
                .data(stats)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
