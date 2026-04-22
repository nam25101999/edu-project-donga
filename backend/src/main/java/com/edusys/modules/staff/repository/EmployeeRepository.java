package com.edusys.modules.staff.repository;

import com.edusys.modules.staff.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
    Optional<Employee> findByEmployeeCode(String employeeCode);
    boolean existsByEmployeeCode(String employeeCode);
    Optional<Employee> findByUserId(UUID userId);
    java.util.List<Employee> findByDepartmentId(UUID departmentId);
}
