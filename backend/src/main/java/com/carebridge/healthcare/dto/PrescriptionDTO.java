package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionDTO {
    private String id;
    private String patientId;
    private String patientName;
    private String doctorId;
    private String doctorName;
    private String medicineId;
    private String medicineName;
    private String dosage;
    private String frequency;
    private Integer duration;
    private String notes;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PrescriptionRequestDTO {
    private String patientId;
    private String doctorId;
    private String medicineId;
    private String dosage;
    private String frequency;
    private Integer duration;
    private String notes;
}
