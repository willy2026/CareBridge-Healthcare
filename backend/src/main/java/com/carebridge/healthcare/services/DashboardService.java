package com.carebridge.healthcare.services;

import com.carebridge.healthcare.dto.DashboardStatsDTO;
import com.carebridge.healthcare.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final PatientRepository patientRepository;
    private final AdmissionRepository admissionRepository;
    private final StaffRepository staffRepository;
    private final DepartmentRepository departmentRepository;
    private final BillingRepository billingRepository;
    private final PharmacyRepository pharmacyRepository;

    public DashboardStatsDTO getDashboardStats() {
        long totalPatients = patientRepository.count();
        long activeAdmissions = admissionRepository.countByStatus("ADMITTED");
        long totalStaff = staffRepository.count();
        long totalDepartments = departmentRepository.count();
        
        Double totalRevenue = billingRepository.getTotalRevenue();
        if (totalRevenue == null) totalRevenue = 0.0;
        
        Double pendingAmount = billingRepository.getPendingAmount();
        if (pendingAmount == null) pendingAmount = 0.0;
        
        long pendingBills = billingRepository.countByStatus("PENDING");
        long lowStockMedicines = pharmacyRepository.findLowStockMedicines().size();

        return DashboardStatsDTO.builder()
                .totalPatients(totalPatients)
                .activeAdmissions(activeAdmissions)
                .totalStaff(totalStaff)
                .totalDepartments(totalDepartments)
                .totalRevenue(totalRevenue)
                .pendingAmount(pendingAmount)
                .pendingBills(pendingBills)
                .lowStockMedicines(lowStockMedicines)
                .build();
    }
}
