package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.LabTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabTestRepository extends JpaRepository<LabTest, String> {
    Page<LabTest> findByPatientId(String patientId, Pageable pageable);
    Page<LabTest> findByAdmissionId(String admissionId, Pageable pageable);
    Page<LabTest> findByStatus(String status, Pageable pageable);
    Page<LabTest> findByTestName(String testName, Pageable pageable);
    
    List<LabTest> findByAdmissionIdAndStatus(String admissionId, String status);
    List<LabTest> findByPatientIdOrderByRequestDateDesc(String patientId);
    
    long countByStatus(String status);
}
