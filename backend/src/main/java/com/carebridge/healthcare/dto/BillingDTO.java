package com.carebridge.healthcare.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingDTO {
    private String id;
    private String patientId;
    private String patientName;
    private String admissionId;
    private String invoiceNumber;
    private LocalDateTime invoiceDate;
    private Double consultationFee;
    private Double treatmentFee;
    private Double medicinesFee;
    private Double labTestFee;
    private Double roomCharges;
    private Double otherCharges;
    private Double totalAmount;
    private Double paidAmount;
    private Double balanceAmount;
    private String status;
    private String paymentMethod;
    private LocalDateTime paymentDate;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class BillingRequestDTO {
    private String patientId;
    private String admissionId;
    private Double consultationFee;
    private Double treatmentFee;
    private Double medicinesFee;
    private Double labTestFee;
    private Double roomCharges;
    private Double otherCharges;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PaymentDTO {
    private Double paidAmount;
    private String paymentMethod;
    private String remarks;
}
