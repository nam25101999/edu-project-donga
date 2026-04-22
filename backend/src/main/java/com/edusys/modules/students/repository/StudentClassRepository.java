package com.edusys.modules.students.repository;

import com.edusys.modules.students.entity.StudentClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentClassRepository extends JpaRepository<StudentClass, UUID> {
    Optional<StudentClass> findByCode(String code);
    java.util.List<StudentClass> findByDepartmentId(UUID departmentId);
    java.util.List<StudentClass> findByMajorId(UUID majorId);
    boolean existsByCode(String code);
}
