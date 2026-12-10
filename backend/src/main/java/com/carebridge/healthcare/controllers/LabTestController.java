package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.LabTestDTO;
import com.carebridge.healthcare.services.LabTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lab-tests")
@RequiredArgsConstructor
public class LabTestController {

    private final LabTestService labTestService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<LabTestDTO>> createLabTest(@RequestBody LabTestDTO labTestDTO) {
        LabTestDTO createdTest = labTestService.createLabTest(labTestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<LabTestDTO>builder()
                        .success(true)
                        .message("Lab Test created successfully")
                        .data(createdTest)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<LabTestDTO>> getLabTestById(@PathVariable String id) {
        LabTestDTO test = labTestService.getLabTestById(id);
        return ResponseEntity.ok(ApiResponseDTO.<LabTestDTO>builder()
                .success(true)
                .message("Lab Test retrieved successfully")
                .data(test)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<LabTestDTO>>> getAllLabTests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<LabTestDTO> tests = labTestService.getAllLabTests(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<LabTestDTO>>builder()
                .success(true)
                .message("Lab Tests retrieved successfully")
                .data(tests)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponseDTO<Page<LabTestDTO>>> getLabTestsByPatient(
            @PathVariable String patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<LabTestDTO> tests = labTestService.getLabTestsByPatient(patientId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<LabTestDTO>>builder()
                .success(true)
                .message("Lab Tests retrieved successfully")
                .data(tests)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/admission/{admissionId}")
    public ResponseEntity<ApiResponseDTO<Page<LabTestDTO>>> getLabTestsByAdmission(
            @PathVariable String admissionId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<LabTestDTO> tests = labTestService.getLabTestsByAdmission(admissionId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<LabTestDTO>>builder()
                .success(true)
                .message("Lab Tests retrieved successfully")
                .data(tests)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponseDTO<Page<LabTestDTO>>> getLabTestsByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<LabTestDTO> tests = labTestService.getLabTestsByStatus(status, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<LabTestDTO>>builder()
                .success(true)
                .message("Lab Tests retrieved successfully")
                .data(tests)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}/results")
    public ResponseEntity<ApiResponseDTO<LabTestDTO>> submitLabTestResult(
            @PathVariable String id,
            @RequestBody LabTestDTO resultDTO) {
        LabTestDTO updatedTest = labTestService.submitLabTestResult(id, resultDTO);
        return ResponseEntity.ok(ApiResponseDTO.<LabTestDTO>builder()
                .success(true)
                .message("Lab Test result submitted successfully")
                .data(updatedTest)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
