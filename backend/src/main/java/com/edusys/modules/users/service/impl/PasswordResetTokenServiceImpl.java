package com.edusys.modules.users.service.impl;

import com.edusys.modules.users.entity.PasswordResetToken;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.PasswordResetTokenRepository;
import com.edusys.modules.users.service.PasswordResetTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PasswordResetTokenServiceImpl implements PasswordResetTokenService {

    private final PasswordResetTokenRepository passwordResetTokenRepository;

    @Override
    @Transactional
    public PasswordResetToken createToken(User user) {
        passwordResetTokenRepository.deleteByUser(user);

        String rawToken = UUID.randomUUID().toString();
        PasswordResetToken resetToken = PasswordResetToken.builder()
                .user(user)
                .token(hashToken(rawToken))
                .expiryDate(Instant.now().plusSeconds(60 * 15)) // 15 minutes
                .build();

        PasswordResetToken savedResult = passwordResetTokenRepository.save(resetToken);
        savedResult.setToken(rawToken); // Store raw for display
        return savedResult;
    }

    @Override
    public Optional<PasswordResetToken> findByToken(String token) {
        return passwordResetTokenRepository.findByToken(hashToken(token));
    }

    @Override
    @Transactional
    public void deleteByUser(User user) {
        passwordResetTokenRepository.deleteByUser(user);
    }

    @Override
    public boolean isExpired(PasswordResetToken token) {
        return token.getExpiryDate().isBefore(Instant.now());
    }

    private String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing token", e);
        }
    }
}
