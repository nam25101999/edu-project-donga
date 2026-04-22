package com.edusys.modules.students.repository;

import com.edusys.modules.students.entity.StudentClassSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface StudentClassSectionRepository extends JpaRepository<StudentClassSection, UUID> {
    List<StudentClassSection> findByStudentId(UUID studentId);
    List<StudentClassSection> findByStudentClassId(UUID studentClassId);
}
