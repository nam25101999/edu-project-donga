package com.edusys.modules.news.repository;

import com.edusys.modules.news.entity.NewsTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface NewsTagRepository extends JpaRepository<NewsTag, UUID> {
    Optional<NewsTag> findByCode(String code);
    Optional<NewsTag> findByName(String name);
}
