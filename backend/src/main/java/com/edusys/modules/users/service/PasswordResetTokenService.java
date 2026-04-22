package com.edusys.modules.users.service;

import com.edusys.modules.users.entity.PasswordResetToken;
import com.edusys.modules.users.entity.User;

import java.util.Optional;

public interface PasswordResetTokenService {
    PasswordResetToken createToken(User user);
    Optional<PasswordResetToken> findByToken(String token);
    void deleteByUser(User user);
    boolean isExpired(PasswordResetToken token);
}
