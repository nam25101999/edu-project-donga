package com.edusys.modules.staff.dto.response;

import com.edusys.modules.users.dto.response.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {
    private UUID id;
    private UserResponse user;
    private String employeeCode;
    private String fullName;
    private java.time.LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String email;
    private String phone;
    private DepartmentResponse department;
    private java.time.LocalDate hireDate;
    private String contractType;
    private java.math.BigDecimal salaryCoefficient;
    private String academicDegree;
    private String academicTitle;
    private String specialization;
    private java.time.LocalDateTime startDate;
    private java.time.LocalDateTime endDate;
    private Set<EmployeePositionResponse> employeePositions;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
