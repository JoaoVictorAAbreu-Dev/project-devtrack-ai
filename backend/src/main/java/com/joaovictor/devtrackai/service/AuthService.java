package com.joaovictor.devtrackai.service;

import com.joaovictor.devtrackai.dto.AuthLoginRequest;
import com.joaovictor.devtrackai.dto.AuthResponse;
import com.joaovictor.devtrackai.dto.UserProfileResponse;
import com.joaovictor.devtrackai.model.UserAccount;
import com.joaovictor.devtrackai.repository.UserAccountRepository;
import com.joaovictor.devtrackai.security.JwtTokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthService(UserAccountRepository userAccountRepository, PasswordEncoder passwordEncoder, JwtTokenService jwtTokenService) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
    }

    public AuthResponse login(AuthLoginRequest request) {
        UserAccount user = userAccountRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        var profile = new UserProfileResponse(user.getUsername(), user.getFullName(), user.getRole());
        return new AuthResponse(jwtTokenService.generateToken(user), profile);
    }
}
