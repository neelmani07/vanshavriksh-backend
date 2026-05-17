package com.vanshavriksh.backend.config;

import com.vanshavriksh.backend.entity.AppUser;
import com.vanshavriksh.backend.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminBootstrap {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.bootstrap-username:admin}")
    private String bootstrapUsername;

    @Value("${app.admin.bootstrap-password:admin}")
    private String bootstrapPassword;

    @EventListener(ApplicationReadyEvent.class)
    public void ensureAdminUser() {
        if (appUserRepository.count() > 0) {
            return;
        }
        AppUser admin = new AppUser();
        admin.setUsername(bootstrapUsername);
        admin.setPassword(passwordEncoder.encode(bootstrapPassword));
        admin.setRole("ADMIN");
        appUserRepository.save(admin);
    }
}
