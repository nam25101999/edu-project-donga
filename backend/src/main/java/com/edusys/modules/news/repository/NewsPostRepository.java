package com.edusys.modules.news.repository;

import com.edusys.modules.news.entity.NewsPost;
import com.edusys.modules.news.entity.NewsStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface NewsPostRepository extends JpaRepository<NewsPost, UUID>, JpaSpecificationExecutor<NewsPost> {
    Optional<NewsPost> findBySlug(String slug);
    Page<NewsPost> findByStatus(NewsStatus status, Pageable pageable);
    Page<NewsPost> findByIsFeaturedTrueAndStatus(NewsStatus status, Pageable pageable);
}
