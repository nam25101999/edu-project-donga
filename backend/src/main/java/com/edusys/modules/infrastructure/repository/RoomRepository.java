package com.edusys.modules.infrastructure.repository;

import com.edusys.modules.infrastructure.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoomRepository extends JpaRepository<Room, UUID> {
    Optional<Room> findByCode(String code);
    List<Room> findByBuildingId(UUID buildingId);
    List<Room> findByFloorId(UUID floorId);
}
