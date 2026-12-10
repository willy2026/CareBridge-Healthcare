package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.DepartmentDTO;
import com.carebridge.healthcare.entities.Department;
import com.carebridge.healthcare.exceptions.DuplicateRecordException;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        if (departmentRepository.existsByName(departmentDTO.getName())) {
            throw new DuplicateRecordException("Department with name " + departmentDTO.getName() + " already exists");
        }

        Department department = Department.builder()
                .name(departmentDTO.getName())
                .description(departmentDTO.getDescription())
                .headOfDepartment(departmentDTO.getHeadOfDepartment())
                .build();

        return mapToDTO(departmentRepository.save(department));
    }

    public DepartmentDTO getDepartmentById(String departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
        return mapToDTO(department);
    }

    public Page<DepartmentDTO> getAllDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public List<DepartmentDTO> getActiveDepartments() {
        return departmentRepository.findByStatusOrderByName("ACTIVE")
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Page<DepartmentDTO> getDepartmentsByStatus(String status, Pageable pageable) {
        return departmentRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public DepartmentDTO updateDepartment(String departmentId, DepartmentDTO departmentDTO) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));

        department.setDescription(departmentDTO.getDescription());
        department.setHeadOfDepartment(departmentDTO.getHeadOfDepartment());
        department.setStatus(departmentDTO.getStatus());

        return mapToDTO(departmentRepository.save(department));
    }

    public void deleteDepartment(String departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
        departmentRepository.delete(department);
    }

    public long getDepartmentCount() {
        return departmentRepository.count();
    }

    private DepartmentDTO mapToDTO(Department department) {
        return DepartmentDTO.builder()
                .id(department.getId())
                .name(department.getName())
                .description(department.getDescription())
                .headOfDepartment(department.getHeadOfDepartment())
                .status(department.getStatus())
                .createdAt(department.getCreatedAt())
                .updatedAt(department.getUpdatedAt())
                .build();
    }
}
