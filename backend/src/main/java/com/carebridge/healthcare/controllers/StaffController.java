package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.StaffDTO;
import com.carebridge.healthcare.entities.Staff;
import com.carebridge.healthcare.services.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<StaffDTO>> createStaff(@RequestBody StaffDTO staffDTO) {
        StaffDTO createdStaff = staffService.createStaff(staffDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<StaffDTO>builder()
                        .success(true)
                        .message("Staff created successfully")
                        .data(createdStaff)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<StaffDTO>> getStaffById(@PathVariable String id) {
        StaffDTO staff = staffService.getStaffById(id);
        return ResponseEntity.ok(ApiResponseDTO.<StaffDTO>builder()
                .success(true)
                .message("Staff retrieved successfully")
                .data(staff)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<StaffDTO>>> getAllStaff(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<StaffDTO> staff = staffService.getAllStaff(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<StaffDTO>>builder()
                .success(true)
                .message("Staff retrieved successfully")
                .data(staff)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<ApiResponseDTO<Page<StaffDTO>>> getStaffByDepartment(
            @PathVariable String departmentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<StaffDTO> staff = staffService.getStaffByDepartment(departmentId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<StaffDTO>>builder()
                .success(true)
                .message("Staff retrieved successfully")
                .data(staff)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/position/{position}")
    public ResponseEntity<ApiResponseDTO<Page<StaffDTO>>> getStaffByPosition(
            @PathVariable Staff.StaffPosition position,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<StaffDTO> staff = staffService.getStaffByPosition(position, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<StaffDTO>>builder()
                .success(true)
                .message("Staff retrieved successfully")
                .data(staff)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<StaffDTO>> updateStaff(
            @PathVariable String id,
            @RequestBody StaffDTO staffDTO) {
        StaffDTO updatedStaff = staffService.updateStaff(id, staffDTO);
        return ResponseEntity.ok(ApiResponseDTO.<StaffDTO>builder()
                .success(true)
                .message("Staff updated successfully")
                .data(updatedStaff)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> deleteStaff(@PathVariable String id) {
        staffService.deleteStaff(id);
        return ResponseEntity.ok(ApiResponseDTO.<Void>builder()
                .success(true)
                .message("Staff deleted successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
