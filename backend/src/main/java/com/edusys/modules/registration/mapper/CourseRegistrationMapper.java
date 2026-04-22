package com.edusys.modules.registration.mapper;

import com.edusys.modules.registration.dto.request.CourseRegistrationRequest;
import com.edusys.modules.registration.dto.response.CourseRegistrationResponse;
import com.edusys.modules.registration.entity.CourseRegistration;
import com.edusys.modules.scheduling.mapper.CourseSectionMapper;
import com.edusys.modules.students.mapper.StudentMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), uses = {StudentMapper.class, CourseSectionMapper.class, RegistrationPeriodMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseRegistrationMapper {

    @Mapping(target = "student", source = "student")
    @Mapping(target = "courseSection", source = "courseSection")
    @Mapping(target = "registrationPeriod", source = "registrationPeriod")
    CourseRegistrationResponse toResponse(CourseRegistration entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    @Mapping(target = "registrationPeriod", ignore = true)
    CourseRegistration toEntity(CourseRegistrationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    @Mapping(target = "registrationPeriod", ignore = true)
    void updateEntity(CourseRegistrationRequest request, @MappingTarget CourseRegistration entity);
}
