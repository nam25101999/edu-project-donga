package com.edusys.modules.staff.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

    private UUID userId;

    @NotBlank(message = "Employee code is required")
    @Size(max = 100, message = "Employee code must not exceed 100 characters")
    private String employeeCode;

    @NotBlank(message = "Full name is required")
    @Size(max = 255, message = "Full name must not exceed 255 characters")
    private String fullName;

    @Email(message = "Invalid email format")
    private String email;

    private String phone;
    
    private java.time.LocalDate dateOfBirth;
    private String gender;
    private String address;
    
    private UUID departmentId;
    
    private java.time.LocalDate hireDate;
    private String contractType;
    private java.math.BigDecimal salaryCoefficient;
    private String academicDegree;
    private String academicTitle;
    private String specialization;
    
    private java.time.LocalDateTime startDate;
    private java.time.LocalDateTime endDate;
    
    private Set<UUID> positionIds;
}
