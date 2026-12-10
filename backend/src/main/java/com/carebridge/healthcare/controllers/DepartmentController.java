package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.DepartmentDTO;
import com.carebridge.healthcare.services.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<DepartmentDTO>> createDepartment(@RequestBody DepartmentDTO departmentDTO) {
        DepartmentDTO createdDept = departmentService.createDepartment(departmentDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<DepartmentDTO>builder()
                        .success(true)
                        .message("Department created successfully")
                        .data(createdDept)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<DepartmentDTO>> getDepartmentById(@PathVariable String id) {
        DepartmentDTO dept = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(ApiResponseDTO.<DepartmentDTO>builder()
                .success(true)
                .message("Department retrieved successfully")
                .data(dept)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<DepartmentDTO>>> getAllDepartments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<DepartmentDTO> depts = departmentService.getAllDepartments(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<DepartmentDTO>>builder()
                .success(true)
                .message("Departments retrieved successfully")
                .data(depts)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/active/all")
    public ResponseEntity<ApiResponseDTO<List<DepartmentDTO>>> getActiveDepartments() {
        List<DepartmentDTO> depts = departmentService.getActiveDepartments();
        return ResponseEntity.ok(ApiResponseDTO.<List<DepartmentDTO>>builder()
                .success(true)
                .message("Active departments retrieved successfully")
                .data(depts)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<DepartmentDTO>> updateDepartment(
            @PathVariable String id,
            @RequestBody DepartmentDTO departmentDTO) {
        DepartmentDTO updatedDept = departmentService.updateDepartment(id, departmentDTO);
        return ResponseEntity.ok(ApiResponseDTO.<DepartmentDTO>builder()
                .success(true)
                .message("Department updated successfully")
                .data(updatedDept)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> deleteDepartment(@PathVariable String id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok(ApiResponseDTO.<Void>builder()
                .success(true)
                .message("Department deleted successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
