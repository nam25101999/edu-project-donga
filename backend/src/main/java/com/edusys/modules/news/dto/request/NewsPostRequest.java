package com.edusys.modules.news.dto.request;

import com.edusys.modules.news.entity.NewsStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsPostRequest {
    @NotBlank(message = "Title is required")
    private String title;

    private String summary;

    @NotBlank(message = "Content is required")
    private String content;

    private String thumbnailUrl;

    private Set<UUID> tagIds;

    private Boolean isFeatured;

    private NewsStatus status;
}
