package com.edusys.modules.news.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.news.dto.request.CommentRequest;
import com.edusys.modules.news.dto.response.CommentResponse;
import com.edusys.modules.news.service.NewsCommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
public class NewsCommentController {

    private final NewsCommentService newsCommentService;

    @GetMapping("/post/{postId}")
    public ResponseEntity<ApiResponse<Page<CommentResponse>>> getPostComments(
            @PathVariable("postId") UUID postId,
            @PageableDefault(size = 10, sort = "createdAt,desc") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(newsCommentService.getCommentsByPost(postId, pageable)));
    }

    @GetMapping("/{commentId}/replies")
    public ResponseEntity<ApiResponse<Page<CommentResponse>>> getReplies(
            @PathVariable("commentId") UUID commentId,
            @PageableDefault(size = 10, sort = "createdAt,asc") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(newsCommentService.getReplies(commentId, pageable)));
    }

    @PostMapping("/post/{postId}")
    public ResponseEntity<ApiResponse<CommentResponse>> postComment(
            @PathVariable("postId") UUID postId,
            @Valid @RequestBody CommentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(newsCommentService.postComment(postId, request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentResponse>> updateComment(
            @PathVariable("id") UUID id,
            @Valid @RequestBody CommentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(newsCommentService.updateComment(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteComment(@PathVariable("id") UUID id) {
        newsCommentService.deleteComment(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
