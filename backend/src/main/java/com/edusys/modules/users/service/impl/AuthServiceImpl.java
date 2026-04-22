package com.edusys.modules.users.service.impl;

import com.edusys.modules.communication.service.EmailService;
import com.edusys.modules.users.dto.request.*;
import com.edusys.modules.users.dto.response.AuthResponse;
import com.edusys.modules.users.dto.response.UserResponse;
import com.edusys.modules.users.entity.PasswordResetToken;
import com.edusys.modules.users.entity.RefreshToken;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.UserRepository;
import com.edusys.modules.users.service.AuthService;
import com.edusys.modules.users.service.PasswordResetTokenService;
import com.edusys.modules.users.service.RefreshTokenService;
import com.edusys.modules.users.service.UserService;
import com.edusys.security.jwt.JwtService;
import com.edusys.security.service.AccountLockService;
import com.edusys.security.service.UserIdentifierResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final UserIdentifierResolver identifierResolver;
    private final AccountLockService accountLockService;
    private final RefreshTokenService refreshTokenService;
    private final PasswordResetTokenService passwordResetTokenService;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse register(UserRequest request) {
        UserResponse userResponse = userService.createUser(request);
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        
        String accessToken = jwtService.generateAccessToken(userDetails);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(userRepository.findByUsername(request.getUsername()).get());
        
        return AuthResponse.builder()
                .token(accessToken)
                .refreshToken(refreshToken.getToken())
                .user(userResponse)
                .build();
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest request) {
        // 1. Resolve User
        User user = identifierResolver.resolveUser(request.getIdentifier())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        // 2. Check if locked
        if (accountLockService.isLocked(user)) {
            throw new LockedException("Account is locked due to multiple failed attempts. Please try again later.");
        }

        try {
            // 3. Authenticate
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), request.getPassword())
            );

            // 4. Success - Reset failed attempts
            accountLockService.resetFailedAttempts(user);
            user.setLastLoginAt(LocalDateTime.now());
            userRepository.save(user);

            // 5. Generate tokens
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
            String accessToken = jwtService.generateAccessToken(userDetails);
            RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

            return AuthResponse.builder()
                    .token(accessToken)
                    .refreshToken(refreshToken.getToken())
                    .user(userService.getByUsername(user.getUsername()))
                    .build();

        } catch (BadCredentialsException e) {
            // 6. Failure - Track attempts
            accountLockService.increaseFailedAttempts(user);
            throw new BadCredentialsException("Invalid credentials");
        }
    }

    @Override
    @Transactional
    public AuthResponse refresh(TokenRefreshRequest request) {
        return refreshTokenService.findByToken(request.getRefreshToken())
                .map(refreshTokenService::verifyExpiration)
                .map(refreshTokenService::rotateToken)
                .map(token -> {
                    UserDetails userDetails = userDetailsService.loadUserByUsername(token.getUser().getUsername());
                    String accessToken = jwtService.generateAccessToken(userDetails);
                    return AuthResponse.builder()
                            .token(accessToken)
                            .refreshToken(token.getToken())
                            .user(userService.getByUsername(token.getUser().getUsername()))
                            .build();
                })
                .orElseThrow(() -> new RuntimeException("Refresh token is not in database!"));
    }

    @Override
    public void forgotPassword(ForgotPasswordRequest request) {
        // Prevent enumeration: always return success
        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            PasswordResetToken token = passwordResetTokenService.createToken(user);
            emailService.sendPasswordResetEmail(user.getEmail(), token.getToken());
        });
    }

    @Override
    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        PasswordResetToken resetToken = passwordResetTokenService.findByToken(request.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid or expired password reset token"));

        if (passwordResetTokenService.isExpired(resetToken)) {
            throw new RuntimeException("Password reset token has expired");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setPasswordChangedAt(LocalDateTime.now());
        userRepository.save(user);

        // Invalidate all active sessions (Logout all devices)
        refreshTokenService.deleteByUser(user);
        passwordResetTokenService.deleteByUser(user);
    }
}
