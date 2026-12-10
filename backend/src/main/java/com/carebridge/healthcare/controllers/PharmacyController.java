package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.PharmacyDTO;
import com.carebridge.healthcare.services.PharmacyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {

    private final PharmacyService pharmacyService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<PharmacyDTO>> addMedicine(@RequestBody PharmacyDTO pharmacyDTO) {
        PharmacyDTO createdMedicine = pharmacyService.addMedicine(pharmacyDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<PharmacyDTO>builder()
                        .success(true)
                        .message("Medicine added successfully")
                        .data(createdMedicine)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<PharmacyDTO>> getMedicineById(@PathVariable String id) {
        PharmacyDTO medicine = pharmacyService.getMedicineById(id);
        return ResponseEntity.ok(ApiResponseDTO.<PharmacyDTO>builder()
                .success(true)
                .message("Medicine retrieved successfully")
                .data(medicine)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<PharmacyDTO>>> getAllMedicines(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<PharmacyDTO> medicines = pharmacyService.getAllMedicines(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<PharmacyDTO>>builder()
                .success(true)
                .message("Medicines retrieved successfully")
                .data(medicines)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponseDTO<Page<PharmacyDTO>>> searchMedicines(
            @RequestParam String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<PharmacyDTO> medicines = pharmacyService.searchMedicines(searchTerm, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<PharmacyDTO>>builder()
                .success(true)
                .message("Medicines retrieved successfully")
                .data(medicines)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/low-stock")
    public ResponseEntity<ApiResponseDTO<List<PharmacyDTO>>> getLowStockMedicines() {
        List<PharmacyDTO> medicines = pharmacyService.getLowStockMedicines();
        return ResponseEntity.ok(ApiResponseDTO.<List<PharmacyDTO>>builder()
                .success(true)
                .message("Low stock medicines retrieved successfully")
                .data(medicines)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<PharmacyDTO>> updateMedicine(
            @PathVariable String id,
            @RequestBody PharmacyDTO pharmacyDTO) {
        PharmacyDTO updatedMedicine = pharmacyService.updateMedicine(id, pharmacyDTO);
        return ResponseEntity.ok(ApiResponseDTO.<PharmacyDTO>builder()
                .success(true)
                .message("Medicine updated successfully")
                .data(updatedMedicine)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}/stock")
    public ResponseEntity<ApiResponseDTO<PharmacyDTO>> updateMedicineStock(
            @PathVariable String id,
            @RequestParam int quantity) {
        PharmacyDTO updatedMedicine = pharmacyService.updateMedicineStock(id, quantity);
        return ResponseEntity.ok(ApiResponseDTO.<PharmacyDTO>builder()
                .success(true)
                .message("Medicine stock updated successfully")
                .data(updatedMedicine)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
