package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OPDVisitDTO {
    private String id;
    private String patientId;
    private String patientName;
    private String doctorId;
    private String doctorName;
    private String departmentId;
    private String departmentName;
    private LocalDateTime visitDate;
    private String reason;
    private String symptoms;
    private String diagnosis;
    private String prescription;
    private String notes;
    private String status;
    private LocalDateTime nextFollowUp;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class OPDVisitRequestDTO {
    private String patientId;
    private String doctorId;
    private String departmentId;
    private String reason;
    private String symptoms;
}
