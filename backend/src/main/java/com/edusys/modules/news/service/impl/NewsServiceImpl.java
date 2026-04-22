package com.edusys.modules.news.service.impl;

import com.edusys.core.annotation.Loggable;
import com.edusys.core.utils.StringUtils;
import com.edusys.modules.news.dto.request.NewsPostRequest;
import com.edusys.modules.news.dto.response.NewsPostResponse;
import com.edusys.modules.news.dto.response.NewsTagResponse;
import com.edusys.modules.news.entity.NewsPost;
import com.edusys.modules.news.entity.NewsStatus;
import com.edusys.modules.news.entity.NewsTag;
import com.edusys.modules.news.mapper.NewsMapper;
import com.edusys.modules.news.repository.NewsPostRepository;
import com.edusys.modules.news.repository.NewsTagRepository;
import com.edusys.modules.news.service.NewsService;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsPostRepository newsPostRepository;
    private final NewsTagRepository newsTagRepository;
    private final UserRepository userRepository;
    private final NewsMapper newsMapper;

    @Override
    @Transactional
    @Loggable(action = "CREATE", entity = "NEWS_POST", value = "Đăng tin tức mới")
    public NewsPostResponse createPost(NewsPostRequest request) {
        User author = getCurrentUser();
        NewsPost post = newsMapper.toEntity(request);
        
        post.setAuthor(author);
        post.setSlug(generateUniqueSlug(request.getTitle()));
        
        if (request.getTagIds() != null && !request.getTagIds().isEmpty()) {
            post.setTags(new HashSet<>(newsTagRepository.findAllById(request.getTagIds())));
        }

        if (post.getStatus() == NewsStatus.PUBLISHED) {
            post.setPublishedAt(LocalDateTime.now());
        }

        return newsMapper.toResponse(newsPostRepository.save(post));
    }

    @Override
    @Transactional
    @Loggable(action = "UPDATE", entity = "NEWS_POST", value = "Cập nhật tin tức")
    public NewsPostResponse updatePost(UUID id, NewsPostRequest request) {
        NewsPost post = newsPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News post not found"));

        NewsStatus oldStatus = post.getStatus();
        newsMapper.updateEntity(request, post);

        if (request.getTagIds() != null) {
            post.setTags(new HashSet<>(newsTagRepository.findAllById(request.getTagIds())));
        }

        if (post.getStatus() == NewsStatus.PUBLISHED && oldStatus != NewsStatus.PUBLISHED) {
            post.setPublishedAt(LocalDateTime.now());
        }

        return newsMapper.toResponse(newsPostRepository.save(post));
    }

    @Override
    @Transactional
    @Loggable(action = "DELETE", entity = "NEWS_POST", value = "Xóa tin tức")
    public void deletePost(UUID id) {
        newsPostRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public NewsPostResponse getPostById(UUID id) {
        return newsPostRepository.findById(id)
                .map(newsMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("News post not found"));
    }

    @Override
    @Transactional
    public NewsPostResponse getPostBySlug(String slug) {
        NewsPost post = newsPostRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("News post not found"));
        
        // Increment view count
        post.setViewCount(post.getViewCount() + 1);
        return newsMapper.toResponse(newsPostRepository.save(post));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsPostResponse> getAllPosts(Pageable pageable, String category, String status, String search) {
        Specification<NewsPost> spec = Specification.where(null);
        
        if (status != null && !status.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), NewsStatus.valueOf(status)));
        }
        
        if (search != null && !search.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.or(
                cb.like(root.get("title"), "%" + search + "%"),
                cb.like(root.get("summary"), "%" + search + "%")
            ));
        }

        return newsPostRepository.findAll(spec, pageable).map(newsMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsPostResponse> getPublicPosts(Pageable pageable, String search) {
        Specification<NewsPost> spec = Specification.where((root, query, cb) -> 
            cb.equal(root.get("status"), NewsStatus.PUBLISHED));
        
        if (search != null && !search.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.or(
                cb.like(root.get("title"), "%" + search + "%"),
                cb.like(root.get("summary"), "%" + search + "%")
            ));
        }

        return newsPostRepository.findAll(spec, pageable).map(newsMapper::toResponse);
    }

    @Override
    @Transactional
    @Loggable(action = "CREATE", entity = "NEWS_TAG", value = "Tạo thẻ tin tức")
    public NewsTagResponse createTag(String name, String code, String description) {
        NewsTag tag = NewsTag.builder()
                .name(name)
                .code(code)
                .description(description)
                .build();
        return newsMapper.toTagResponse(newsTagRepository.save(tag));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NewsTagResponse> getAllTags() {
        return newsTagRepository.findAll().stream()
                .map(newsMapper::toTagResponse)
                .collect(Collectors.toList());
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private String generateUniqueSlug(String title) {
        String slug = StringUtils.toSlug(title);
        String uniqueSlug = slug;
        int counter = 1;
        while (newsPostRepository.findBySlug(uniqueSlug).isPresent()) {
            uniqueSlug = slug + "-" + counter++;
        }
        return uniqueSlug;
    }
}
