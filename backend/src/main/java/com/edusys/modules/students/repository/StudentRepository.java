package com.edusys.modules.students.repository;

import com.edusys.modules.students.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    Optional<Student> findByCode(String code);
    boolean existsByCode(String code);
    java.util.List<Student> findByStudentClassId(UUID classId);
    Optional<Student> findByUserId(UUID userId);
}
