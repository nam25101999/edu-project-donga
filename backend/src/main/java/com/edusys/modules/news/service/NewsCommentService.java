package com.edusys.modules.news.service;

import com.edusys.modules.news.dto.request.CommentRequest;
import com.edusys.modules.news.dto.response.CommentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface NewsCommentService {
    CommentResponse postComment(UUID postId, CommentRequest request);
    CommentResponse updateComment(UUID commentId, CommentRequest request);
    void deleteComment(UUID commentId);
    Page<CommentResponse> getCommentsByPost(UUID postId, Pageable pageable);
    Page<CommentResponse> getReplies(UUID commentId, Pageable pageable);
}
