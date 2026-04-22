package com.edusys.modules.news.dto.response;

import com.edusys.modules.users.dto.response.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponse {
    private UUID id;
    private String content;
    private UserResponse user;
    private List<CommentResponse> replies;
    private LocalDateTime createdAt;
    private Boolean isDeleted;
}
