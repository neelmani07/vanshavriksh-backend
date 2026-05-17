package com.vanshavriksh.backend.service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class LoginAttemptService {

    private final int maxAttempts;
    private final long windowMs;
    private final Map<String, AttemptState> attemptsByUsername = new ConcurrentHashMap<>();

    public LoginAttemptService(
            @Value("${app.auth.max-login-attempts:5}") int maxAttempts,
            @Value("${app.auth.login-window-ms:900000}") long windowMs
    ) {
        this.maxAttempts = maxAttempts;
        this.windowMs = windowMs;
    }

    public boolean isBlocked(String username) {
        AttemptState state = attemptsByUsername.get(username);
        if (state == null) {
            return false;
        }
        long now = Instant.now().toEpochMilli();
        if (now - state.windowStartMs > windowMs) {
            attemptsByUsername.remove(username);
            return false;
        }
        return state.failures >= maxAttempts;
    }

    public void recordFailure(String username) {
        long now = Instant.now().toEpochMilli();
        attemptsByUsername.compute(username, (k, state) -> {
            if (state == null || now - state.windowStartMs > windowMs) {
                return new AttemptState(1, now);
            }
            state.failures++;
            return state;
        });
    }

    public void clear(String username) {
        attemptsByUsername.remove(username);
    }

    private static final class AttemptState {
        private int failures;
        private final long windowStartMs;

        private AttemptState(int failures, long windowStartMs) {
            this.failures = failures;
            this.windowStartMs = windowStartMs;
        }
    }
}
