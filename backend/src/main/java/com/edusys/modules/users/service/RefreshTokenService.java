package com.edusys.modules.users.service;

import com.edusys.modules.users.entity.RefreshToken;
import com.edusys.modules.users.entity.User;

import java.util.Optional;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(User user);
    RefreshToken verifyExpiration(RefreshToken token);
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(User user);
    RefreshToken rotateToken(RefreshToken oldToken);
}
