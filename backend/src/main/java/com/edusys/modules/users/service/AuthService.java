package com.edusys.modules.users.service;

import com.edusys.modules.users.dto.request.*;
import com.edusys.modules.users.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(UserRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refresh(TokenRefreshRequest request);
    void forgotPassword(ForgotPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
}
