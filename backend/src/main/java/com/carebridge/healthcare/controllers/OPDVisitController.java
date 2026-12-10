package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.OPDVisitDTO;
import com.carebridge.healthcare.services.OPDVisitService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/opd-visits")
@RequiredArgsConstructor
public class OPDVisitController {

    private final OPDVisitService opdVisitService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<OPDVisitDTO>> createOPDVisit(@RequestBody OPDVisitDTO opdVisitDTO) {
        OPDVisitDTO createdVisit = opdVisitService.createOPDVisit(opdVisitDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<OPDVisitDTO>builder()
                        .success(true)
                        .message("OPD Visit created successfully")
                        .data(createdVisit)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<OPDVisitDTO>> getOPDVisitById(@PathVariable String id) {
        OPDVisitDTO visit = opdVisitService.getOPDVisitById(id);
        return ResponseEntity.ok(ApiResponseDTO.<OPDVisitDTO>builder()
                .success(true)
                .message("OPD Visit retrieved successfully")
                .data(visit)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<OPDVisitDTO>>> getAllOPDVisits(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<OPDVisitDTO> visits = opdVisitService.getAllOPDVisits(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<OPDVisitDTO>>builder()
                .success(true)
                .message("OPD Visits retrieved successfully")
                .data(visits)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponseDTO<Page<OPDVisitDTO>>> getOPDVisitsByPatient(
            @PathVariable String patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<OPDVisitDTO> visits = opdVisitService.getOPDVisitsByPatient(patientId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<OPDVisitDTO>>builder()
                .success(true)
                .message("OPD Visits retrieved successfully")
                .data(visits)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<ApiResponseDTO<Page<OPDVisitDTO>>> getOPDVisitsByDoctor(
            @PathVariable String doctorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<OPDVisitDTO> visits = opdVisitService.getOPDVisitsByDoctor(doctorId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<OPDVisitDTO>>builder()
                .success(true)
                .message("OPD Visits retrieved successfully")
                .data(visits)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<ApiResponseDTO<Page<OPDVisitDTO>>> getOPDVisitsByDepartment(
            @PathVariable String departmentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<OPDVisitDTO> visits = opdVisitService.getOPDVisitsByDepartment(departmentId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<OPDVisitDTO>>builder()
                .success(true)
                .message("OPD Visits retrieved successfully")
                .data(visits)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<OPDVisitDTO>> updateOPDVisit(
            @PathVariable String id,
            @RequestBody OPDVisitDTO opdVisitDTO) {
        OPDVisitDTO updatedVisit = opdVisitService.updateOPDVisit(id, opdVisitDTO);
        return ResponseEntity.ok(ApiResponseDTO.<OPDVisitDTO>builder()
                .success(true)
                .message("OPD Visit updated successfully")
                .data(updatedVisit)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
