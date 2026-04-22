package com.edusys.modules.communication.repository;

import com.edusys.modules.communication.entity.EmailGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmailGroupRepository extends JpaRepository<EmailGroup, UUID> {
    Optional<EmailGroup> findByName(String name);
}
