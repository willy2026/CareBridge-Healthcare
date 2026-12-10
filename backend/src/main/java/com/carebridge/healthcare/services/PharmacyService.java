package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.PharmacyDTO;
import com.carebridge.healthcare.entities.Pharmacy;
import com.carebridge.healthcare.exceptions.DuplicateRecordException;
import com.carebridge.healthcare.exceptions.ResourceNotFoundException;
import com.carebridge.healthcare.repositories.PharmacyRepository;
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
public class PharmacyService {

    private final PharmacyRepository pharmacyRepository;

    public PharmacyDTO addMedicine(PharmacyDTO pharmacyDTO) {
        if (pharmacyRepository.findByMedicineName(pharmacyDTO.getMedicineName()).isPresent()) {
            throw new DuplicateRecordException("Medicine with name " + pharmacyDTO.getMedicineName() + " already exists");
        }

        Pharmacy medicine = Pharmacy.builder()
                .medicineName(pharmacyDTO.getMedicineName())
                .description(pharmacyDTO.getDescription())
                .medicineDosage(pharmacyDTO.getMedicineDosage())
                .quantity(pharmacyDTO.getQuantity())
                .reorderLevel(pharmacyDTO.getReorderLevel())
                .price(pharmacyDTO.getPrice())
                .supplier(pharmacyDTO.getSupplier())
                .expiryDate(pharmacyDTO.getExpiryDate())
                .build();

        return mapToDTO(pharmacyRepository.save(medicine));
    }

    public PharmacyDTO getMedicineById(String medicineId) {
        Pharmacy medicine = pharmacyRepository.findById(medicineId)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found"));
        return mapToDTO(medicine);
    }

    public Page<PharmacyDTO> getAllMedicines(Pageable pageable) {
        return pharmacyRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<PharmacyDTO> searchMedicines(String searchTerm, Pageable pageable) {
        return pharmacyRepository.searchMedicines(searchTerm, pageable)
                .map(this::mapToDTO);
    }

    public Page<PharmacyDTO> getMedicinesByStatus(String status, Pageable pageable) {
        return pharmacyRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    public List<PharmacyDTO> getLowStockMedicines() {
        return pharmacyRepository.findLowStockMedicines()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public PharmacyDTO updateMedicine(String medicineId, PharmacyDTO pharmacyDTO) {
        Pharmacy medicine = pharmacyRepository.findById(medicineId)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found"));

        medicine.setDescription(pharmacyDTO.getDescription());
        medicine.setMedicineDosage(pharmacyDTO.getMedicineDosage());
        medicine.setQuantity(pharmacyDTO.getQuantity());
        medicine.setReorderLevel(pharmacyDTO.getReorderLevel());
        medicine.setPrice(pharmacyDTO.getPrice());
        medicine.setSupplier(pharmacyDTO.getSupplier());
        medicine.setExpiryDate(pharmacyDTO.getExpiryDate());

        return mapToDTO(pharmacyRepository.save(medicine));
    }

    public PharmacyDTO updateMedicineStock(String medicineId, int quantity) {
        Pharmacy medicine = pharmacyRepository.findById(medicineId)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found"));

        medicine.setQuantity(medicine.getQuantity() + quantity);
        return mapToDTO(pharmacyRepository.save(medicine));
    }

    public long getTotalMedicinesCount() {
        return pharmacyRepository.count();
    }

    private PharmacyDTO mapToDTO(Pharmacy medicine) {
        return PharmacyDTO.builder()
                .id(medicine.getId())
                .medicineName(medicine.getMedicineName())
                .description(medicine.getDescription())
                .medicineDosage(medicine.getMedicineDosage())
                .quantity(medicine.getQuantity())
                .reorderLevel(medicine.getReorderLevel())
                .price(medicine.getPrice())
                .supplier(medicine.getSupplier())
                .expiryDate(medicine.getExpiryDate())
                .status(medicine.getStatus())
                .createdAt(medicine.getCreatedAt())
                .updatedAt(medicine.getUpdatedAt())
                .build();
    }
}
