package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.OPDVisit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OPDVisitRepository extends JpaRepository<OPDVisit, String> {
    Page<OPDVisit> findByPatientId(String patientId, Pageable pageable);
    Page<OPDVisit> findByDoctorId(String doctorId, Pageable pageable);
    Page<OPDVisit> findByDepartmentId(String departmentId, Pageable pageable);
    
    @Query("SELECT o FROM OPDVisit o WHERE o.visitDate BETWEEN :startDate AND :endDate")
    Page<OPDVisit> findVisitsBetweenDates(@Param("startDate") LocalDateTime startDate,
                                          @Param("endDate") LocalDateTime endDate, Pageable pageable);
    
    @Query("SELECT o FROM OPDVisit o WHERE o.patient.id = :patientId AND o.nextFollowUp IS NOT NULL")
    List<OPDVisit> findFollowUpsByPatient(@Param("patientId") String patientId);
    
    long countByStatus(String status);
}
