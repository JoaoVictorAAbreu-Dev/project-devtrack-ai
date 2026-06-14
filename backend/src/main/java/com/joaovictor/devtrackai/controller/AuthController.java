package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.AuthLoginRequest;
import com.joaovictor.devtrackai.dto.AuthResponse;
import com.joaovictor.devtrackai.dto.UserProfileResponse;
import com.joaovictor.devtrackai.repository.UserAccountRepository;
import com.joaovictor.devtrackai.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserAccountRepository userAccountRepository;

    public AuthController(AuthService authService, UserAccountRepository userAccountRepository) {
        this.authService = authService;
        this.userAccountRepository = userAccountRepository;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthLoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public UserProfileResponse me(Authentication authentication) {
        return userAccountRepository.findByUsername(authentication.getName())
                .map(user -> new UserProfileResponse(user.getUsername(), user.getFullName(), user.getRole()))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
