package com.edusys.modules.scheduling.repository;

import com.edusys.modules.scheduling.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, UUID> {
    List<Schedule> findByCourseSectionId(UUID courseSectionId);
    List<Schedule> findByLecturerId(UUID lecturerId);
    List<Schedule> findByRoomId(UUID roomId);
    List<Schedule> findByDate(LocalDate date);
}
