package com.edusys.modules.news.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.news.dto.response.NewsPostResponse;
import com.edusys.modules.news.dto.response.NewsTagResponse;
import com.edusys.modules.news.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<NewsPostResponse>>> getPublicNews(
            @PageableDefault(size = 10, sort = "publishedAt,desc") Pageable pageable,
            @RequestParam(name = "search", required = false) String search) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getPublicPosts(pageable, search)));
    }

    @GetMapping("/{slug}")
    public ResponseEntity<ApiResponse<NewsPostResponse>> getNewsBySlug(@PathVariable("slug") String slug) {
        return ResponseEntity.ok(ApiResponse.success(newsService.getPostBySlug(slug)));
    }

    @GetMapping("/tags")
    public ResponseEntity<ApiResponse<List<NewsTagResponse>>> getAllTags() {
        return ResponseEntity.ok(ApiResponse.success(newsService.getAllTags()));
    }
}
