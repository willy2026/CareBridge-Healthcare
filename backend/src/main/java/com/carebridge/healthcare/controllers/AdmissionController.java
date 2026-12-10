package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.AdmissionDTO;
import com.carebridge.healthcare.services.AdmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admissions")
@RequiredArgsConstructor
public class AdmissionController {

    private final AdmissionService admissionService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<AdmissionDTO>> createAdmission(@RequestBody AdmissionDTO admissionDTO) {
        AdmissionDTO createdAdmission = admissionService.createAdmission(admissionDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<AdmissionDTO>builder()
                        .success(true)
                        .message("Admission created successfully")
                        .data(createdAdmission)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<AdmissionDTO>> getAdmissionById(@PathVariable String id) {
        AdmissionDTO admission = admissionService.getAdmissionById(id);
        return ResponseEntity.ok(ApiResponseDTO.<AdmissionDTO>builder()
                .success(true)
                .message("Admission retrieved successfully")
                .data(admission)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<AdmissionDTO>>> getAllAdmissions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<AdmissionDTO> admissions = admissionService.getAllAdmissions(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<AdmissionDTO>>builder()
                .success(true)
                .message("Admissions retrieved successfully")
                .data(admissions)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponseDTO<Page<AdmissionDTO>>> getAdmissionsByPatient(
            @PathVariable String patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<AdmissionDTO> admissions = admissionService.getAdmissionsByPatient(patientId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<AdmissionDTO>>builder()
                .success(true)
                .message("Admissions retrieved successfully")
                .data(admissions)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponseDTO<Page<AdmissionDTO>>> getAdmissionsByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<AdmissionDTO> admissions = admissionService.getAdmissionsByStatus(status, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<AdmissionDTO>>builder()
                .success(true)
                .message("Admissions retrieved successfully")
                .data(admissions)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<ApiResponseDTO<Page<AdmissionDTO>>> getAdmissionsByDepartment(
            @PathVariable String departmentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<AdmissionDTO> admissions = admissionService.getAdmissionsByDepartment(departmentId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<AdmissionDTO>>builder()
                .success(true)
                .message("Admissions retrieved successfully")
                .data(admissions)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<AdmissionDTO>> updateAdmission(
            @PathVariable String id,
            @RequestBody AdmissionDTO admissionDTO) {
        AdmissionDTO updatedAdmission = admissionService.updateAdmission(id, admissionDTO);
        return ResponseEntity.ok(ApiResponseDTO.<AdmissionDTO>builder()
                .success(true)
                .message("Admission updated successfully")
                .data(updatedAdmission)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}/discharge")
    public ResponseEntity<ApiResponseDTO<AdmissionDTO>> dischargeAdmission(@PathVariable String id) {
        AdmissionDTO dischargedAdmission = admissionService.dischargeAdmission(id);
        return ResponseEntity.ok(ApiResponseDTO.<AdmissionDTO>builder()
                .success(true)
                .message("Admission discharged successfully")
                .data(dischargedAdmission)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
