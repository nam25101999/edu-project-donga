package com.edusys.modules.news.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.news.dto.request.NewsPostRequest;
import com.edusys.modules.news.dto.response.NewsPostResponse;
import com.edusys.modules.news.dto.response.NewsTagResponse;
import com.edusys.modules.news.service.NewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/news")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
public class NewsAdminController {

    private final NewsService newsService;

    @PostMapping
    public ResponseEntity<ApiResponse<NewsPostResponse>> createPost(@Valid @RequestBody NewsPostRequest request) {
        return ResponseEntity.ok(ApiResponse.success(newsService.createPost(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NewsPostResponse>> updatePost(
            @PathVariable("id") UUID id,
            @Valid @RequestBody NewsPostRequest request) {
        return ResponseEntity.ok(ApiResponse.success(newsService.updatePost(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePost(@PathVariable("id") UUID id) {
        newsService.deletePost(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<NewsPostResponse>>> getAllNews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(name = "status", required = false) String status,
            @RequestParam(name = "search", required = false) String search) {
        var pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ResponseEntity.ok(ApiResponse.success(newsService.getAllPosts(pageable, null, status, search)));
    }

    @PostMapping("/tags")
    public ResponseEntity<ApiResponse<NewsTagResponse>> createTag(
            @RequestParam String name,
            @RequestParam String code,
            @RequestParam(name = "description", required = false) String description) {
        return ResponseEntity.ok(ApiResponse.success(newsService.createTag(name, code, description)));
    }
}
