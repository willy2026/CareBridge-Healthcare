package com.carebridge.healthcare.controllers;

import com.carebridge.healthcare.dto.ApiResponseDTO;
import com.carebridge.healthcare.dto.BillingDTO;
import com.carebridge.healthcare.dto.PaymentDTO;
import com.carebridge.healthcare.services.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<BillingDTO>> createBilling(@RequestBody BillingDTO billingDTO) {
        BillingDTO createdBilling = billingService.createBilling(billingDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.<BillingDTO>builder()
                        .success(true)
                        .message("Billing created successfully")
                        .data(createdBilling)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<BillingDTO>> getBillingById(@PathVariable String id) {
        BillingDTO billing = billingService.getBillingById(id);
        return ResponseEntity.ok(ApiResponseDTO.<BillingDTO>builder()
                .success(true)
                .message("Billing retrieved successfully")
                .data(billing)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<Page<BillingDTO>>> getAllBillings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<BillingDTO> billings = billingService.getAllBillings(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<BillingDTO>>builder()
                .success(true)
                .message("Billings retrieved successfully")
                .data(billings)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponseDTO<Page<BillingDTO>>> getBillingsByPatient(
            @PathVariable String patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<BillingDTO> billings = billingService.getBillingsByPatient(patientId, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<BillingDTO>>builder()
                .success(true)
                .message("Billings retrieved successfully")
                .data(billings)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponseDTO<Page<BillingDTO>>> getBillingsByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<BillingDTO> billings = billingService.getBillingsByStatus(status, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponseDTO.<Page<BillingDTO>>builder()
                .success(true)
                .message("Billings retrieved successfully")
                .data(billings)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PostMapping("/{id}/payment")
    public ResponseEntity<ApiResponseDTO<BillingDTO>> recordPayment(
            @PathVariable String id,
            @RequestBody PaymentDTO paymentDTO) {
        BillingDTO updatedBilling = billingService.recordPayment(id, paymentDTO.getPaidAmount(), 
                                                                   paymentDTO.getPaymentMethod(), 
                                                                   paymentDTO.getRemarks());
        return ResponseEntity.ok(ApiResponseDTO.<BillingDTO>builder()
                .success(true)
                .message("Payment recorded successfully")
                .data(updatedBilling)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/revenue/total")
    public ResponseEntity<ApiResponseDTO<Double>> getTotalRevenue() {
        Double revenue = billingService.getTotalRevenue();
        return ResponseEntity.ok(ApiResponseDTO.<Double>builder()
                .success(true)
                .message("Total revenue retrieved successfully")
                .data(revenue)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/pending/amount")
    public ResponseEntity<ApiResponseDTO<Double>> getPendingAmount() {
        Double pending = billingService.getPendingAmount();
        return ResponseEntity.ok(ApiResponseDTO.<Double>builder()
                .success(true)
                .message("Pending amount retrieved successfully")
                .data(pending)
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
