package com.edusys.modules.news.service;

import com.edusys.modules.news.dto.request.NewsPostRequest;
import com.edusys.modules.news.dto.response.NewsPostResponse;
import com.edusys.modules.news.dto.response.NewsTagResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface NewsService {
    // News Posts
    NewsPostResponse createPost(NewsPostRequest request);
    NewsPostResponse updatePost(UUID id, NewsPostRequest request);
    void deletePost(UUID id);
    NewsPostResponse getPostById(UUID id);
    NewsPostResponse getPostBySlug(String slug);
    Page<NewsPostResponse> getAllPosts(Pageable pageable, String category, String status, String search);
    Page<NewsPostResponse> getPublicPosts(Pageable pageable, String search);

    // Tags
    NewsTagResponse createTag(String name, String code, String description);
    List<NewsTagResponse> getAllTags();
}
