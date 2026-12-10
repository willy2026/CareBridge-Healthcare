package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PharmacyDTO {
    private String id;
    private String medicineName;
    private String description;
    private String medicineDosage;
    private Integer quantity;
    private Integer reorderLevel;
    private Double price;
    private String supplier;
    private LocalDateTime expiryDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PharmacyRequestDTO {
    private String medicineName;
    private String description;
    private String medicineDosage;
    private Integer quantity;
    private Integer reorderLevel;
    private Double price;
    private String supplier;
    private LocalDateTime expiryDate;
}
