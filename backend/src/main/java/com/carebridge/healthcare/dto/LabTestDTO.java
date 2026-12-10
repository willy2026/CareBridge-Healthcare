package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabTestDTO {
    private String id;
    private String patientId;
    private String patientName;
    private String admissionId;
    private String testName;
    private String testType;
    private String description;
    private String status;
    private LocalDateTime requestDate;
    private LocalDateTime sampleCollectionDate;
    private LocalDateTime resultDate;
    private String result;
    private String normalRange;
    private String interpretation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class LabTestRequestDTO {
    private String patientId;
    private String admissionId;
    private String testName;
    private String testType;
    private String description;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class LabTestResultDTO {
    private String result;
    private String normalRange;
    private String interpretation;
}
