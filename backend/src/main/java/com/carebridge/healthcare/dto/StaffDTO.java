package com.carebridge.healthcare.dto;

import com.carebridge.healthcare.entities.Staff;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaffDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String employeeId;
    private String email;
    private String phoneNumber;
    private String departmentId;
    private String departmentName;
    private Staff.StaffPosition position;
    private String qualifications;
    private String licenseNumber;
    private LocalDateTime licenseExpiryDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class StaffRequestDTO {
    private String firstName;
    private String lastName;
    private String employeeId;
    private String email;
    private String phoneNumber;
    private String departmentId;
    private Staff.StaffPosition position;
    private String qualifications;
    private String licenseNumber;
    private LocalDateTime licenseExpiryDate;
}
