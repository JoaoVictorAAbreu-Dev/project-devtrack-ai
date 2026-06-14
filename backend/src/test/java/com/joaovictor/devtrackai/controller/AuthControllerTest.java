package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.AuthResponse;
import com.joaovictor.devtrackai.dto.UserProfileResponse;
import com.joaovictor.devtrackai.repository.UserAccountRepository;
import com.joaovictor.devtrackai.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
class AuthControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockBean
    AuthService authService;

    @MockBean
    UserAccountRepository userAccountRepository;

    @Test
    void shouldLoginUser() throws Exception {
        given(authService.login(any())).willReturn(new AuthResponse("token-123", new UserProfileResponse("devtrack.admin", "DevTrack Admin", "ADMIN")));

        mockMvc.perform(post("/api/auth/login")
                        .with(csrf())
                        .contentType("application/json")
                        .content("{\"username\":\"devtrack.admin\",\"password\":\"devtrack@123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("token-123"))
                .andExpect(jsonPath("$.user.username").value("devtrack.admin"));
    }

    @Test
    void shouldReturnLoggedUserProfile() throws Exception {
        var user = new com.joaovictor.devtrackai.model.UserAccount("devtrack.admin", "hash", "DevTrack Admin", "ADMIN");
        when(userAccountRepository.findByUsername("devtrack.admin")).thenReturn(java.util.Optional.of(user));

        mockMvc.perform(get("/api/auth/me")
                        .with(SecurityMockMvcRequestPostProcessors.authentication(
                                new UsernamePasswordAuthenticationToken("devtrack.admin", null))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("devtrack.admin"))
                .andExpect(jsonPath("$.fullName").value("DevTrack Admin"));
    }
}
