package com.edusys.modules.infrastructure.repository;

import com.edusys.modules.infrastructure.entity.Floor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FloorRepository extends JpaRepository<Floor, UUID> {
    Optional<Floor> findByCode(String code);
    List<Floor> findByBuildingId(UUID buildingId);
}
