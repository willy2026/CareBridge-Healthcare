package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmissionDTO {
    private String id;
    private String patientId;
    private String patientName;
    private String departmentId;
    private String departmentName;
    private String doctorId;
    private String doctorName;
    private LocalDateTime admissionDate;
    private LocalDateTime dischargeDate;
    private String status;
    private String reason;
    private String diagnosis;
    private String treatment;
    private String notes;
    private String roomNumber;
    private String bedNumber;
    private String wardType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class AdmissionRequestDTO {
    private String patientId;
    private String departmentId;
    private String doctorId;
    private String reason;
    private String roomNumber;
    private String bedNumber;
    private String wardType;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class AdmissionUpdateDTO {
    private String diagnosis;
    private String treatment;
    private String notes;
    private String status;
}
