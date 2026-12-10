package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.PatientDTO;
import com.carebridge.healthcare.entities.Patient;
import com.carebridge.healthcare.exceptions.BadRequestException;
import com.carebridge.healthcare.exceptions.DuplicateRecordException;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientDTO createPatient(PatientDTO patientDTO) {
        if (patientRepository.findByEmail(patientDTO.getEmail()).isPresent()) {
            throw new DuplicateRecordException("Patient with email " + patientDTO.getEmail() + " already exists");
        }

        Patient patient = Patient.builder()
                .firstName(patientDTO.getFirstName())
                .lastName(patientDTO.getLastName())
                .email(patientDTO.getEmail())
                .phoneNumber(patientDTO.getPhoneNumber())
                .dateOfBirth(patientDTO.getDateOfBirth())
                .gender(patientDTO.getGender())
                .address(patientDTO.getAddress())
                .emergencyContact(patientDTO.getEmergencyContact())
                .medicalHistory(patientDTO.getMedicalHistory())
                .allergies(patientDTO.getAllergies())
                .build();

        return mapToDTO(patientRepository.save(patient));
    }

    public PatientDTO getPatientById(String patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        return mapToDTO(patient);
    }

    public Page<PatientDTO> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<PatientDTO> searchPatients(String searchTerm, String status, Pageable pageable) {
        if (searchTerm == null || searchTerm.isEmpty()) {
            searchTerm = "";
        }
        if (status == null || status.isEmpty()) {
            status = "ACTIVE";
        }
        return patientRepository.searchPatients(searchTerm, status, pageable)
                .map(this::mapToDTO);
    }

    public Page<PatientDTO> getPatientsByStatus(String status, Pageable pageable) {
        return patientRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public PatientDTO updatePatient(String patientId, PatientDTO patientDTO) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));

        patient.setFirstName(patientDTO.getFirstName());
        patient.setLastName(patientDTO.getLastName());
        patient.setPhoneNumber(patientDTO.getPhoneNumber());
        patient.setAddress(patientDTO.getAddress());
        patient.setEmergencyContact(patientDTO.getEmergencyContact());
        patient.setMedicalHistory(patientDTO.getMedicalHistory());
        patient.setAllergies(patientDTO.getAllergies());
        patient.setStatus(patientDTO.getStatus());

        return mapToDTO(patientRepository.save(patient));
    }

    public void deletePatient(String patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        patientRepository.delete(patient);
    }

    public long getPatientCount() {
        return patientRepository.count();
    }

    public long getActivePatientCount() {
        return patientRepository.countByStatus("ACTIVE");
    }

    private PatientDTO mapToDTO(Patient patient) {
        return PatientDTO.builder()
                .id(patient.getId())
                .firstName(patient.getFirstName())
                .lastName(patient.getLastName())
                .email(patient.getEmail())
                .phoneNumber(patient.getPhoneNumber())
                .dateOfBirth(patient.getDateOfBirth())
                .gender(patient.getGender())
                .address(patient.getAddress())
                .emergencyContact(patient.getEmergencyContact())
                .medicalHistory(patient.getMedicalHistory())
                .allergies(patient.getAllergies())
                .status(patient.getStatus())
                .createdAt(patient.getCreatedAt())
                .updatedAt(patient.getUpdatedAt())
                .build();
    }
}
