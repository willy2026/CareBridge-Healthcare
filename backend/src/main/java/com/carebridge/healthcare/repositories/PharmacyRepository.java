package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.Pharmacy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface PharmacyRepository extends JpaRepository<Pharmacy, String> {
    Optional<Pharmacy> findByMedicineName(String medicineName);
    Page<Pharmacy> findByStatus(String status, Pageable pageable);
    
    @Query("SELECT p FROM Pharmacy p WHERE p.quantity <= p.reorderLevel AND p.status = 'AVAILABLE'")
    List<Pharmacy> findLowStockMedicines();
    
    @Query("SELECT p FROM Pharmacy p WHERE p.medicineName LIKE %:searchTerm% OR p.medicineDosage LIKE %:searchTerm%")
    Page<Pharmacy> searchMedicines(String searchTerm, Pageable pageable);
    
    long countByStatus(String status);
}
