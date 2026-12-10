package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.AdmissionDTO;
import com.carebridge.healthcare.entities.Admission;
import com.carebridge.healthcare.entities.Patient;
import com.carebridge.healthcare.entities.Department;
import com.carebridge.healthcare.entities.Staff;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.AdmissionRepository;
import com.carebridge.healthcare.repositories.PatientRepository;
import com.carebridge.healthcare.repositories.DepartmentRepository;
import com.carebridge.healthcare.repositories.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final PatientRepository patientRepository;
    private final DepartmentRepository departmentRepository;
    private final StaffRepository staffRepository;

    public AdmissionDTO createAdmission(AdmissionDTO admissionDTO) {
        Patient patient = patientRepository.findById(admissionDTO.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        Department department = departmentRepository.findById(admissionDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        Staff doctor = staffRepository.findById(admissionDTO.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Admission admission = Admission.builder()
                .patient(patient)
                .department(department)
                .doctor(doctor)
                .admissionDate(LocalDateTime.now())
                .reason(admissionDTO.getReason())
                .roomNumber(admissionDTO.getRoomNumber())
                .bedNumber(admissionDTO.getBedNumber())
                .wardType(admissionDTO.getWardType())
                .build();

        return mapToDTO(admissionRepository.save(admission));
    }

    public AdmissionDTO getAdmissionById(String admissionId) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Admission not found"));
        return mapToDTO(admission);
    }

    public Page<AdmissionDTO> getAllAdmissions(Pageable pageable) {
        return admissionRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<AdmissionDTO> getAdmissionsByPatient(String patientId, Pageable pageable) {
        return admissionRepository.findByPatientId(patientId, pageable)
                .map(this::mapToDTO);
    }

    public Page<AdmissionDTO> getAdmissionsByStatus(String status, Pageable pageable) {
        return admissionRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public Page<AdmissionDTO> getAdmissionsByDepartment(String departmentId, Pageable pageable) {
        return admissionRepository.findByDepartmentId(departmentId, pageable)
                .map(this::mapToDTO);
    }

    public AdmissionDTO updateAdmission(String admissionId, AdmissionDTO admissionDTO) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Admission not found"));

        admission.setDiagnosis(admissionDTO.getDiagnosis());
        admission.setTreatment(admissionDTO.getTreatment());
        admission.setNotes(admissionDTO.getNotes());
        admission.setStatus(admissionDTO.getStatus());

        return mapToDTO(admissionRepository.save(admission));
    }

    public AdmissionDTO dischargeAdmission(String admissionId) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Admission not found"));

        admission.setDischargeDate(LocalDateTime.now());
        admission.setStatus("DISCHARGED");

        return mapToDTO(admissionRepository.save(admission));
    }

    public long getActiveAdmissionCount() {
        return admissionRepository.countByStatus("ADMITTED");
    }

    private AdmissionDTO mapToDTO(Admission admission) {
        return AdmissionDTO.builder()
                .id(admission.getId())
                .patientId(admission.getPatient().getId())
                .patientName(admission.getPatient().getFirstName() + " " + admission.getPatient().getLastName())
                .departmentId(admission.getDepartment() != null ? admission.getDepartment().getId() : null)
                .departmentName(admission.getDepartment() != null ? admission.getDepartment().getName() : null)
                .doctorId(admission.getDoctor() != null ? admission.getDoctor().getId() : null)
                .doctorName(admission.getDoctor() != null ? 
                        admission.getDoctor().getFirstName() + " " + admission.getDoctor().getLastName() : null)
                .admissionDate(admission.getAdmissionDate())
                .dischargeDate(admission.getDischargeDate())
                .status(admission.getStatus())
                .reason(admission.getReason())
                .diagnosis(admission.getDiagnosis())
                .treatment(admission.getTreatment())
                .notes(admission.getNotes())
                .roomNumber(admission.getRoomNumber())
                .bedNumber(admission.getBedNumber())
                .wardType(admission.getWardType())
                .createdAt(admission.getCreatedAt())
                .updatedAt(admission.getUpdatedAt())
                .build();
    }
}
