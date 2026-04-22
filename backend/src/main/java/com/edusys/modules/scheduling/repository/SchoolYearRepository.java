package com.edusys.modules.scheduling.repository;

import com.edusys.modules.scheduling.entity.SchoolYear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SchoolYearRepository extends JpaRepository<SchoolYear, UUID> {
    Optional<SchoolYear> findByCode(String code);
}
