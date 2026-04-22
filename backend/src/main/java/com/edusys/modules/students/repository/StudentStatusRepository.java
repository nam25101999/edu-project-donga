package com.edusys.modules.students.repository;

import com.edusys.modules.students.entity.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface StudentStatusRepository extends JpaRepository<StudentStatus, UUID> {
    List<StudentStatus> findByStudentId(UUID studentId);
}
