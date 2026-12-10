package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.BillingDTO;
import com.carebridge.healthcare.entities.Billing;
import com.carebridge.healthcare.entities.Patient;
import com.carebridge.healthcare.entities.Admission;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.BillingRepository;
import com.carebridge.healthcare.repositories.PatientRepository;
import com.carebridge.healthcare.repositories.AdmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class BillingService {

    private final BillingRepository billingRepository;
    private final PatientRepository patientRepository;
    private final AdmissionRepository admissionRepository;

    public BillingDTO createBilling(BillingDTO billingDTO) {
        Patient patient = patientRepository.findById(billingDTO.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        Admission admission = null;
        if (billingDTO.getAdmissionId() != null && !billingDTO.getAdmissionId().isEmpty()) {
            admission = admissionRepository.findById(billingDTO.getAdmissionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Admission not found"));
        }

        Double totalAmount = billingDTO.getConsultationFee() + billingDTO.getTreatmentFee() + 
                            billingDTO.getMedicinesFee() + billingDTO.getLabTestFee() + 
                            billingDTO.getRoomCharges() + (billingDTO.getOtherCharges() != null ? billingDTO.getOtherCharges() : 0.0);

        String invoiceNumber = "INV-" + UUID.randomUUID().toString().substring(0, 8);

        Billing billing = Billing.builder()
                .patient(patient)
                .admission(admission)
                .invoiceNumber(invoiceNumber)
                .invoiceDate(LocalDateTime.now())
                .consultationFee(billingDTO.getConsultationFee())
                .treatmentFee(billingDTO.getTreatmentFee())
                .medicinesFee(billingDTO.getMedicinesFee())
                .labTestFee(billingDTO.getLabTestFee())
                .roomCharges(billingDTO.getRoomCharges())
                .otherCharges(billingDTO.getOtherCharges() != null ? billingDTO.getOtherCharges() : 0.0)
                .totalAmount(totalAmount)
                .paidAmount(0.0)
                .balanceAmount(totalAmount)
                .build();

        return mapToDTO(billingRepository.save(billing));
    }

    public BillingDTO getBillingById(String billingId) {
        Billing billing = billingRepository.findById(billingId)
                .orElseThrow(() -> new ResourceNotFoundException("Billing not found"));
        return mapToDTO(billing);
    }

    public Page<BillingDTO> getAllBillings(Pageable pageable) {
        return billingRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<BillingDTO> getBillingsByPatient(String patientId, Pageable pageable) {
        return billingRepository.findByPatientId(patientId, pageable)
                .map(this::mapToDTO);
    }

    public Page<BillingDTO> getBillingsByStatus(String status, Pageable pageable) {
        return billingRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public BillingDTO recordPayment(String billingId, Double paidAmount, String paymentMethod, String remarks) {
        Billing billing = billingRepository.findById(billingId)
                .orElseThrow(() -> new ResourceNotFoundException("Billing not found"));

        Double newPaidAmount = billing.getPaidAmount() + paidAmount;
        Double newBalanceAmount = billing.getTotalAmount() - newPaidAmount;

        billing.setPaidAmount(newPaidAmount);
        billing.setBalanceAmount(newBalanceAmount);
        billing.setPaymentMethod(paymentMethod);
        billing.setPaymentDate(LocalDateTime.now());
        billing.setRemarks(remarks);

        if (newBalanceAmount <= 0) {
            billing.setStatus("PAID");
        } else {
            billing.setStatus("PARTIAL");
        }

        return mapToDTO(billingRepository.save(billing));
    }

    public Double getTotalRevenue() {
        Double revenue = billingRepository.getTotalRevenue();
        return revenue != null ? revenue : 0.0;
    }

    public Double getPendingAmount() {
        Double pending = billingRepository.getPendingAmount();
        return pending != null ? pending : 0.0;
    }

    public long getPendingBillCount() {
        return billingRepository.countByStatus("PENDING");
    }

    private BillingDTO mapToDTO(Billing billing) {
        return BillingDTO.builder()
                .id(billing.getId())
                .patientId(billing.getPatient().getId())
                .patientName(billing.getPatient().getFirstName() + " " + billing.getPatient().getLastName())
                .admissionId(billing.getAdmission() != null ? billing.getAdmission().getId() : null)
                .invoiceNumber(billing.getInvoiceNumber())
                .invoiceDate(billing.getInvoiceDate())
                .consultationFee(billing.getConsultationFee())
                .treatmentFee(billing.getTreatmentFee())
                .medicinesFee(billing.getMedicinesFee())
                .labTestFee(billing.getLabTestFee())
                .roomCharges(billing.getRoomCharges())
                .otherCharges(billing.getOtherCharges())
                .totalAmount(billing.getTotalAmount())
                .paidAmount(billing.getPaidAmount())
                .balanceAmount(billing.getBalanceAmount())
                .status(billing.getStatus())
                .paymentMethod(billing.getPaymentMethod())
                .paymentDate(billing.getPaymentDate())
                .remarks(billing.getRemarks())
                .createdAt(billing.getCreatedAt())
                .updatedAt(billing.getUpdatedAt())
                .build();
    }
}
