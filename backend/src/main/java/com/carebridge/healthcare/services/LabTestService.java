package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.LabTestDTO;
import com.carebridge.healthcare.entities.LabTest;
import com.carebridge.healthcare.entities.Patient;
import com.carebridge.healthcare.entities.Admission;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.LabTestRepository;
import com.carebridge.healthcare.repositories.PatientRepository;
import com.carebridge.healthcare.repositories.AdmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class LabTestService {

    private final LabTestRepository labTestRepository;
    private final PatientRepository patientRepository;
    private final AdmissionRepository admissionRepository;

    public LabTestDTO createLabTest(LabTestDTO labTestDTO) {
        Patient patient = patientRepository.findById(labTestDTO.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        Admission admission = null;
        if (labTestDTO.getAdmissionId() != null && !labTestDTO.getAdmissionId().isEmpty()) {
            admission = admissionRepository.findById(labTestDTO.getAdmissionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Admission not found"));
        }

        LabTest test = LabTest.builder()
                .patient(patient)
                .admission(admission)
                .testName(labTestDTO.getTestName())
                .testType(labTestDTO.getTestType())
                .description(labTestDTO.getDescription())
                .requestDate(LocalDateTime.now())
                .build();

        return mapToDTO(labTestRepository.save(test));
    }

    public LabTestDTO getLabTestById(String testId) {
        LabTest test = labTestRepository.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Lab Test not found"));
        return mapToDTO(test);
    }

    public Page<LabTestDTO> getAllLabTests(Pageable pageable) {
        return labTestRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<LabTestDTO> getLabTestsByPatient(String patientId, Pageable pageable) {
        return labTestRepository.findByPatientId(patientId, pageable)
                .map(this::mapToDTO);
    }

    public Page<LabTestDTO> getLabTestsByAdmission(String admissionId, Pageable pageable) {
        return labTestRepository.findByAdmissionId(admissionId, pageable)
                .map(this::mapToDTO);
    }

    public Page<LabTestDTO> getLabTestsByStatus(String status, Pageable pageable) {
        return labTestRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public LabTestDTO submitLabTestResult(String testId, LabTestDTO resultDTO) {
        LabTest test = labTestRepository.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Lab Test not found"));

        test.setResult(resultDTO.getResult());
        test.setNormalRange(resultDTO.getNormalRange());
        test.setInterpretation(resultDTO.getInterpretation());
        test.setResultDate(LocalDateTime.now());
        test.setStatus("COMPLETED");
        test.setSampleCollectionDate(LocalDateTime.now());

        return mapToDTO(labTestRepository.save(test));
    }

    public long getPendingLabTestCount() {
        return labTestRepository.countByStatus("PENDING");
    }

    private LabTestDTO mapToDTO(LabTest test) {
        return LabTestDTO.builder()
                .id(test.getId())
                .patientId(test.getPatient().getId())
                .patientName(test.getPatient().getFirstName() + " " + test.getPatient().getLastName())
                .admissionId(test.getAdmission() != null ? test.getAdmission().getId() : null)
                .testName(test.getTestName())
                .testType(test.getTestType())
                .description(test.getDescription())
                .status(test.getStatus())
                .requestDate(test.getRequestDate())
                .sampleCollectionDate(test.getSampleCollectionDate())
                .resultDate(test.getResultDate())
                .result(test.getResult())
                .normalRange(test.getNormalRange())
                .interpretation(test.getInterpretation())
                .createdAt(test.getCreatedAt())
                .updatedAt(test.getUpdatedAt())
                .build();
    }
}
