package com.edusys.modules.news.dto.response;

import com.edusys.modules.news.entity.NewsStatus;
import com.edusys.modules.users.dto.response.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsPostResponse {
    private UUID id;
    private String title;
    private String slug;
    private String summary;
    private String content;
    private String thumbnailUrl;
    private UserResponse author;
    private Set<NewsTagResponse> tags;
    private Long viewCount;
    private Boolean isFeatured;
    private LocalDateTime publishedAt;
    private NewsStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
