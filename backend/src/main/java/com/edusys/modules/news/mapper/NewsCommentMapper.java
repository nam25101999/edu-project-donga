package com.edusys.modules.news.mapper;

import com.edusys.modules.news.dto.response.CommentResponse;
import com.edusys.modules.news.entity.NewsComment;
import com.edusys.modules.users.mapper.UserMapper;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
    builder = @Builder(disableBuilder = true),
    componentModel = "spring",
    uses = {UserMapper.class},
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface NewsCommentMapper {
    CommentResponse toResponse(NewsComment entity);
}
