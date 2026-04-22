package com.edusys.modules.staff.repository;

import com.edusys.modules.staff.entity.EmployeePosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EmployeePositionRepository extends JpaRepository<EmployeePosition, UUID> {
    boolean existsByPositionIdAndEndDateIsNull(UUID positionId);
    boolean existsByPositionIdAndEmployeeIdNotAndEndDateIsNull(UUID positionId, UUID employeeId);
}
