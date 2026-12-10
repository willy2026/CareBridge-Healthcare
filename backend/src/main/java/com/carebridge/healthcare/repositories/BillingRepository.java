package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.Billing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface BillingRepository extends JpaRepository<Billing, String> {
    Optional<Billing> findByInvoiceNumber(String invoiceNumber);
    Page<Billing> findByPatientId(String patientId, Pageable pageable);
    Page<Billing> findByStatus(String status, Pageable pageable);
    
    @Query("SELECT b FROM Billing b WHERE b.invoiceDate BETWEEN :startDate AND :endDate")
    Page<Billing> findBillingsByDateRange(@Param("startDate") LocalDateTime startDate,
                                         @Param("endDate") LocalDateTime endDate, Pageable pageable);
    
    @Query("SELECT SUM(b.totalAmount) FROM Billing b WHERE b.status = 'PAID'")
    Double getTotalRevenue();
    
    @Query("SELECT SUM(b.balanceAmount) FROM Billing b WHERE b.status = 'PENDING'")
    Double getPendingAmount();
    
    long countByStatus(String status);
}
