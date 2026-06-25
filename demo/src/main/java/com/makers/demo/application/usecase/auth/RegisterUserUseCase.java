package com.makers.demo.application.usecase.auth;

import com.makers.demo.application.dto.request.RegisterRequestDTO;
import com.makers.demo.application.dto.response.UserResponseDTO;
import com.makers.demo.domain.enums.UserRole;
import com.makers.demo.domain.model.User;
import com.makers.demo.domain.repository.UserRepository;
import com.makers.demo.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RegisterUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserUseCase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO execute(RegisterRequestDTO dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new BusinessException("El email ya está registrado", HttpStatus.CONFLICT);
        }

        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole(UserRole.USER);
        user.setCreatedAt(LocalDateTime.now());

        return UserResponseDTO.from(userRepository.save(user));
    }
}
