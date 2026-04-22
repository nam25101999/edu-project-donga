package com.edusys.modules.registration.service;

import com.edusys.modules.registration.dto.request.CourseRegistrationRequest;
import com.edusys.modules.registration.dto.response.CourseRegistrationResponse;

import java.util.List;
import java.util.UUID;

public interface RegistrationService {
    List<CourseRegistrationResponse> getStudentRegistrations(UUID studentId);
    CourseRegistrationResponse registerCourse(CourseRegistrationRequest request);
    void cancelRegistration(UUID registrationId);
}
