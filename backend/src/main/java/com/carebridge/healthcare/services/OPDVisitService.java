package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.OPDVisitDTO;
import com.carebridge.healthcare.entities.OPDVisit;
import com.carebridge.healthcare.entities.Patient;
import com.carebridge.healthcare.entities.Staff;
import com.carebridge.healthcare.entities.Department;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.OPDVisitRepository;
import com.carebridge.healthcare.repositories.PatientRepository;
import com.carebridge.healthcare.repositories.StaffRepository;
import com.carebridge.healthcare.repositories.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class OPDVisitService {

    private final OPDVisitRepository opdVisitRepository;
    private final PatientRepository patientRepository;
    private final StaffRepository staffRepository;
    private final DepartmentRepository departmentRepository;

    public OPDVisitDTO createOPDVisit(OPDVisitDTO opdVisitDTO) {
        Patient patient = patientRepository.findById(opdVisitDTO.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        Staff doctor = staffRepository.findById(opdVisitDTO.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Department department = departmentRepository.findById(opdVisitDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        OPDVisit visit = OPDVisit.builder()
                .patient(patient)
                .doctor(doctor)
                .department(department)
                .visitDate(LocalDateTime.now())
                .reason(opdVisitDTO.getReason())
                .symptoms(opdVisitDTO.getSymptoms())
                .build();

        return mapToDTO(opdVisitRepository.save(visit));
    }

    public OPDVisitDTO getOPDVisitById(String visitId) {
        OPDVisit visit = opdVisitRepository.findById(visitId)
                .orElseThrow(() -> new ResourceNotFoundException("OPD Visit not found"));
        return mapToDTO(visit);
    }

    public Page<OPDVisitDTO> getAllOPDVisits(Pageable pageable) {
        return opdVisitRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<OPDVisitDTO> getOPDVisitsByPatient(String patientId, Pageable pageable) {
        return opdVisitRepository.findByPatientId(patientId, pageable)
                .map(this::mapToDTO);
    }

    public Page<OPDVisitDTO> getOPDVisitsByDoctor(String doctorId, Pageable pageable) {
        return opdVisitRepository.findByDoctorId(doctorId, pageable)
                .map(this::mapToDTO);
    }

    public Page<OPDVisitDTO> getOPDVisitsByDepartment(String departmentId, Pageable pageable) {
        return opdVisitRepository.findByDepartmentId(departmentId, pageable)
                .map(this::mapToDTO);
    }

    public OPDVisitDTO updateOPDVisit(String visitId, OPDVisitDTO opdVisitDTO) {
        OPDVisit visit = opdVisitRepository.findById(visitId)
                .orElseThrow(() -> new ResourceNotFoundException("OPD Visit not found"));

        visit.setDiagnosis(opdVisitDTO.getDiagnosis());
        visit.setPrescription(opdVisitDTO.getPrescription());
        visit.setNotes(opdVisitDTO.getNotes());
        visit.setNextFollowUp(opdVisitDTO.getNextFollowUp());

        return mapToDTO(opdVisitRepository.save(visit));
    }

    private OPDVisitDTO mapToDTO(OPDVisit visit) {
        return OPDVisitDTO.builder()
                .id(visit.getId())
                .patientId(visit.getPatient().getId())
                .patientName(visit.getPatient().getFirstName() + " " + visit.getPatient().getLastName())
                .doctorId(visit.getDoctor() != null ? visit.getDoctor().getId() : null)
                .doctorName(visit.getDoctor() != null ? 
                        visit.getDoctor().getFirstName() + " " + visit.getDoctor().getLastName() : null)
                .departmentId(visit.getDepartment() != null ? visit.getDepartment().getId() : null)
                .departmentName(visit.getDepartment() != null ? visit.getDepartment().getName() : null)
                .visitDate(visit.getVisitDate())
                .reason(visit.getReason())
                .symptoms(visit.getSymptoms())
                .diagnosis(visit.getDiagnosis())
                .prescription(visit.getPrescription())
                .notes(visit.getNotes())
                .status(visit.getStatus())
                .nextFollowUp(visit.getNextFollowUp())
                .createdAt(visit.getCreatedAt())
                .updatedAt(visit.getUpdatedAt())
                .build();
    }
}
