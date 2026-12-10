package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.Staff;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String> {
    Optional<Staff> findByEmail(String email);
    Optional<Staff> findByEmployeeId(String employeeId);
    Page<Staff> findByPosition(Staff.StaffPosition position, Pageable pageable);
    Page<Staff> findByDepartmentId(String departmentId, Pageable pageable);
    Page<Staff> findByStatus(String status, Pageable pageable);
    List<Staff> findByPositionAndStatus(Staff.StaffPosition position, String status);
    List<Staff> findByDepartmentIdAndStatus(String departmentId, String status);
    long countByStatus(String status);
}
