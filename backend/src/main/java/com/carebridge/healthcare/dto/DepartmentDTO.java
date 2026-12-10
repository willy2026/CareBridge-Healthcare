package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentDTO {
    private String id;
    private String name;
    private String description;
    private String headOfDepartment;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class DepartmentRequestDTO {
    private String name;
    private String description;
    private String headOfDepartment;
}
