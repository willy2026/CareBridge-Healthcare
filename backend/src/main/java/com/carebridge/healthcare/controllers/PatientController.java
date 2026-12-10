package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.PatientDTO;
import com.carebridge.healthcare.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<PatientDTO>> createPatient(@RequestBody PatientDTO patientDTO) {
        PatientDTO createdPatient = patientService.createPatient(patientDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<PatientDTO>builder()
                        .success(true)
                        .message("Patient created successfully")
                        .data(createdPatient)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<PatientDTO>> getPatientById(@PathVariable String id) {
        PatientDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(ApiResponseDTO.<PatientDTO>builder()
                .success(true)
                .message("Patient retrieved successfully")
                .data(patient)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<PatientDTO>>> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<PatientDTO> patients = patientService.getAllPatients(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<PatientDTO>>builder()
                .success(true)
                .message("Patients retrieved successfully")
                .data(patients)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponseDTO<Page<PatientDTO>>> searchPatients(
            @RequestParam(required = false) String searchTerm,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<PatientDTO> patients = patientService.searchPatients(searchTerm, status, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<PatientDTO>>builder()
                .success(true)
                .message("Patients searched successfully")
                .data(patients)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<PatientDTO>> updatePatient(
            @PathVariable String id,
            @RequestBody PatientDTO patientDTO) {
        PatientDTO updatedPatient = patientService.updatePatient(id, patientDTO);
        return ResponseEntity.ok(ApiResponseDTO.<PatientDTO>builder()
                .success(true)
                .message("Patient updated successfully")
                .data(updatedPatient)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> deletePatient(@PathVariable String id) {
        patientService.deletePatient(id);
        return ResponseEntity.ok(ApiResponseDTO.<Void>builder()
                .success(true)
                .message("Patient deleted successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
