package com.edusys.modules.news.mapper;

import com.edusys.modules.news.dto.request.NewsPostRequest;
import com.edusys.modules.news.dto.response.NewsPostResponse;
import com.edusys.modules.news.dto.response.NewsTagResponse;
import com.edusys.modules.news.entity.NewsPost;
import com.edusys.modules.news.entity.NewsTag;
import com.edusys.modules.users.mapper.UserMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {
        UserMapper.class }, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NewsMapper {

    NewsPostResponse toResponse(NewsPost entity);

    NewsTagResponse toTagResponse(NewsTag entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "tags", ignore = true)
    @Mapping(target = "comments", ignore = true)
    @Mapping(target = "viewCount", ignore = true)
    @Mapping(target = "publishedAt", ignore = true)
    NewsPost toEntity(NewsPostRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "tags", ignore = true)
    @Mapping(target = "comments", ignore = true)
    @Mapping(target = "viewCount", ignore = true)
    @Mapping(target = "publishedAt", ignore = true)
    void updateEntity(NewsPostRequest request, @MappingTarget NewsPost entity);
}
