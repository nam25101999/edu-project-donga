package com.edusys.modules.students.repository;

import com.edusys.modules.students.entity.AdvisorClassSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AdvisorClassSectionRepository extends JpaRepository<AdvisorClassSection, UUID> {
    List<AdvisorClassSection> findByStudentClassId(UUID studentClassId);
    List<AdvisorClassSection> findByEmployeeId(UUID employeeId);
}
