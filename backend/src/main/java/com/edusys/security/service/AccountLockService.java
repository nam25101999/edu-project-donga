package com.edusys.security.service;

import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AccountLockService {

    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final long LOCK_TIME_DURATION = 15; // 15 minutes

    private final UserRepository userRepository;

    @Transactional
    public void increaseFailedAttempts(User user) {
        int newFailAttempts = (user.getFailedLoginAttempts() == null ? 0 : user.getFailedLoginAttempts()) + 1;
        user.setFailedLoginAttempts(newFailAttempts);

        if (newFailAttempts >= MAX_FAILED_ATTEMPTS) {
            lock(user);
        }
        userRepository.save(user);
    }

    @Transactional
    public void resetFailedAttempts(User user) {
        user.setFailedLoginAttempts(0);
        user.setLockTime(null);
        userRepository.save(user);
    }

    public boolean isLocked(User user) {
        if (user.getLockTime() == null) {
            return false;
        }
        
        // Check if lock duration has expired
        if (user.getLockTime().plusMinutes(LOCK_TIME_DURATION).isBefore(LocalDateTime.now())) {
            // Auto unlock would happen here logically, but we return false to indicate it can be tried
            return false;
        }
        
        return true;
    }

    private void lock(User user) {
        user.setLockTime(LocalDateTime.now());
    }
}
