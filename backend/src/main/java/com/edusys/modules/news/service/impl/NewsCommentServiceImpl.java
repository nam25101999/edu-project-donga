package com.edusys.modules.news.service.impl;

import com.edusys.core.annotation.Loggable;
import com.edusys.modules.news.dto.request.CommentRequest;
import com.edusys.modules.news.dto.response.CommentResponse;
import com.edusys.modules.news.entity.NewsComment;
import com.edusys.modules.news.entity.NewsPost;
import com.edusys.modules.news.mapper.NewsCommentMapper;
import com.edusys.modules.news.repository.NewsCommentRepository;
import com.edusys.modules.news.repository.NewsPostRepository;
import com.edusys.modules.news.service.NewsCommentService;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NewsCommentServiceImpl implements NewsCommentService {

    private final NewsCommentRepository newsCommentRepository;
    private final NewsPostRepository newsPostRepository;
    private final UserRepository userRepository;
    private final NewsCommentMapper newsCommentMapper;

    @Override
    @Transactional
    public CommentResponse postComment(UUID postId, CommentRequest request) {
        NewsPost post = newsPostRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("News post not found"));
        
        User user = getCurrentUser();
        
        NewsComment comment = NewsComment.builder()
                .content(request.getContent())
                .post(post)
                .user(user)
                .build();

        if (request.getParentId() != null) {
            NewsComment parent = newsCommentRepository.findById(request.getParentId())
                    .orElseThrow(() -> new RuntimeException("Parent comment not found"));
            comment.setParent(parent);
        }

        return newsCommentMapper.toResponse(newsCommentRepository.save(comment));
    }

    @Override
    @Transactional
    public CommentResponse updateComment(UUID commentId, CommentRequest request) {
        NewsComment comment = newsCommentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        
        User user = getCurrentUser();
        if (!comment.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You can only edit your own comments");
        }

        comment.setContent(request.getContent());
        return newsCommentMapper.toResponse(newsCommentRepository.save(comment));
    }

    @Override
    @Transactional
    @Loggable(action = "DELETE", entity = "NEWS_COMMENT", value = "Xóa bình luận")
    public void deleteComment(UUID commentId) {
        NewsComment comment = newsCommentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        
        User user = getCurrentUser();
        
        // Allow author or Admin/Staff to delete
        boolean isAdmin = user.getRoles().stream()
                .anyMatch(r -> r.getCode().equals("ADMIN") || r.getCode().equals("STAFF"));
        
        if (!comment.getUser().getId().equals(user.getId()) && !isAdmin) {
            throw new RuntimeException("You don't have permission to delete this comment");
        }

        comment.setIsDeleted(true);
        newsCommentRepository.save(comment);
    }

    @Override
    public Page<CommentResponse> getCommentsByPost(UUID postId, Pageable pageable) {
        return newsCommentRepository.findByPostIdAndParentIsNullAndIsDeletedFalse(postId, pageable)
                .map(newsCommentMapper::toResponse);
    }

    @Override
    public Page<CommentResponse> getReplies(UUID commentId, Pageable pageable) {
        return newsCommentRepository.findByParentIdAndIsDeletedFalse(commentId, pageable)
                .map(newsCommentMapper::toResponse);
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
