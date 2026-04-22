package com.edusys.modules.news.repository;

import com.edusys.modules.news.entity.NewsComment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface NewsCommentRepository extends JpaRepository<NewsComment, UUID> {
    Page<NewsComment> findByPostIdAndParentIsNullAndIsDeletedFalse(UUID postId, Pageable pageable);
    Page<NewsComment> findByParentIdAndIsDeletedFalse(UUID parentId, Pageable pageable);
}
