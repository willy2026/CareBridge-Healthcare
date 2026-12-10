package com.carebridge.healthcare.repositories;

import com.carebridge.healthcare.entities.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, String> {
    Optional<Department> findByName(String name);
    Page<Department> findByStatus(String status, Pageable pageable);
    List<Department> findByStatusOrderByName(String status);
    boolean existsByName(String name);
    long countByStatus(String status);
}
