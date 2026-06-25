package com.makers.demo.infrastructure.config;

import com.makers.demo.domain.enums.UserRole;
import com.makers.demo.infrastructure.persistence.entity.UserEntity;
import com.makers.demo.infrastructure.persistence.jpa.UserJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserJpaRepository userJpaRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserJpaRepository userJpaRepository, PasswordEncoder passwordEncoder) {
        this.userJpaRepository = userJpaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createUserIfNotExists("Admin", "admin@test.com", "123", UserRole.ADMIN);
        createUserIfNotExists("Usuario Prueba", "usuario@test.com", "123", UserRole.USER);
    }

    private void createUserIfNotExists(String name, String email, String password, UserRole role) {
        if (!userJpaRepository.existsByEmail(email)) {
            UserEntity user = new UserEntity();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(passwordEncoder.encode(password));
            user.setRole(role);
            user.setCreatedAt(LocalDateTime.now());
            userJpaRepository.save(user);
            System.out.println("Usuario creado: " + email + " [" + role + "]");
        }
    }
}