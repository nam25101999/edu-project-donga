package com.edusys.modules.users.service;

import com.edusys.modules.users.dto.request.PasswordChangeRequest;
import com.edusys.modules.users.dto.request.UpdateProfileRequest;
import com.edusys.modules.users.dto.request.UserRequest;
import com.edusys.modules.users.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
    Page<UserResponse> getAllUsers(String search, String role, Boolean active, Pageable pageable);

    UserResponse getUserById(UUID id);

    UserResponse createUser(UserRequest request);

    UserResponse updateUser(UUID id, UserRequest request);

    void deleteUser(UUID id);

    UserResponse getByUsername(String username);

    UserResponse getCurrentUser();

    UserResponse updateProfile(UpdateProfileRequest request);

    void changePassword(PasswordChangeRequest request);
}
