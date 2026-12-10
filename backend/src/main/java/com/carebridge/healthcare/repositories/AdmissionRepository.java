package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.Admission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AdmissionRepository extends JpaRepository<Admission, String> {
    Page<Admission> findByPatientId(String patientId, Pageable pageable);
    Page<Admission> findByStatus(String status, Pageable pageable);
    Page<Admission> findByDepartmentId(String departmentId, Pageable pageable);
    List<Admission> findByPatientIdAndStatus(String patientId, String status);
    
    @Query("SELECT a FROM Admission a WHERE a.status = 'ADMITTED' AND a.admissionDate >= :startDate")
    List<Admission> findCurrentAdmissions(@Param("startDate") LocalDateTime startDate);
    
    @Query("SELECT a FROM Admission a WHERE a.dischargeDate IS NOT NULL " +
           "AND a.dischargeDate BETWEEN :startDate AND :endDate")
    Page<Admission> findDischargedInPeriod(@Param("startDate") LocalDateTime startDate, 
                                          @Param("endDate") LocalDateTime endDate, Pageable pageable);
    
    long countByStatus(String status);
}
