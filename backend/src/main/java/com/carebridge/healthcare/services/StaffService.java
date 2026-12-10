package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.StaffDTO;
import com.carebridge.healthcare.entities.Staff;
import com.carebridge.healthcare.entities.Department;
import com.carebridge.healthcare.exceptions.DuplicateRecordException;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.StaffRepository;
import com.carebridge.healthcare.repositories.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class StaffService {

    private final StaffRepository staffRepository;
    private final DepartmentRepository departmentRepository;

    public StaffDTO createStaff(StaffDTO staffDTO) {
        if (staffRepository.findByEmail(staffDTO.getEmail()).isPresent()) {
            throw new DuplicateRecordException("Staff with email " + staffDTO.getEmail() + " already exists");
        }

        Department department = departmentRepository.findById(staffDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + staffDTO.getDepartmentId()));

        Staff staff = Staff.builder()
                .firstName(staffDTO.getFirstName())
                .lastName(staffDTO.getLastName())
                .employeeId(staffDTO.getEmployeeId())
                .email(staffDTO.getEmail())
                .phoneNumber(staffDTO.getPhoneNumber())
                .department(department)
                .position(staffDTO.getPosition())
                .qualifications(staffDTO.getQualifications())
                .licenseNumber(staffDTO.getLicenseNumber())
                .licenseExpiryDate(staffDTO.getLicenseExpiryDate())
                .build();

        return mapToDTO(staffRepository.save(staff));
    }

    public StaffDTO getStaffById(String staffId) {
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with id: " + staffId));
        return mapToDTO(staff);
    }

    public Page<StaffDTO> getAllStaff(Pageable pageable) {
        return staffRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<StaffDTO> getStaffByDepartment(String departmentId, Pageable pageable) {
        return staffRepository.findByDepartmentId(departmentId, pageable)
                .map(this::mapToDTO);
    }

    public Page<StaffDTO> getStaffByPosition(Staff.StaffPosition position, Pageable pageable) {
        return staffRepository.findByPosition(position, pageable)
                .map(this::mapToDTO);
    }

    public Page<StaffDTO> getStaffByStatus(String status, Pageable pageable) {
        return staffRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public StaffDTO updateStaff(String staffId, StaffDTO staffDTO) {
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with id: " + staffId));

        staff.setFirstName(staffDTO.getFirstName());
        staff.setLastName(staffDTO.getLastName());
        staff.setPhoneNumber(staffDTO.getPhoneNumber());
        staff.setQualifications(staffDTO.getQualifications());
        staff.setLicenseNumber(staffDTO.getLicenseNumber());
        staff.setLicenseExpiryDate(staffDTO.getLicenseExpiryDate());

        return mapToDTO(staffRepository.save(staff));
    }

    public void deleteStaff(String staffId) {
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with id: " + staffId));
        staffRepository.delete(staff);
    }

    public long getStaffCount() {
        return staffRepository.count();
    }

    private StaffDTO mapToDTO(Staff staff) {
        return StaffDTO.builder()
                .id(staff.getId())
                .firstName(staff.getFirstName())
                .lastName(staff.getLastName())
                .employeeId(staff.getEmployeeId())
                .email(staff.getEmail())
                .phoneNumber(staff.getPhoneNumber())
                .departmentId(staff.getDepartment() != null ? staff.getDepartment().getId() : null)
                .departmentName(staff.getDepartment() != null ? staff.getDepartment().getName() : null)
                .position(staff.getPosition())
                .qualifications(staff.getQualifications())
                .licenseNumber(staff.getLicenseNumber())
                .licenseExpiryDate(staff.getLicenseExpiryDate())
                .status(staff.getStatus())
                .createdAt(staff.getCreatedAt())
                .updatedAt(staff.getUpdatedAt())
                .build();
    }
}
