package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.Prescription;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, String> {
    Page<Prescription> findByPatientId(String patientId, Pageable pageable);
    Page<Prescription> findByDoctorId(String doctorId, Pageable pageable);
    Page<Prescription> findByStatus(String status, Pageable pageable);
    
    List<Prescription> findByPatientIdAndStatus(String patientId, String status);
    List<Prescription> findByMedicineId(String medicineId);
    
    long countByStatus(String status);
}
