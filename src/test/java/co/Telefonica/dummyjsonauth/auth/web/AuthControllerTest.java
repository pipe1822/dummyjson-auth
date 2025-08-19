package co.Telefonica.dummyjsonauth.auth.web;

import co.telefonica.dummyjsonauth.auth.application.usecase.LoginUserUseCase;
import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import co.telefonica.dummyjsonauth.auth.infrastructure.http.AuthClientAdapter;
import co.telefonica.dummyjsonauth.auth.web.AuthController;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("removal")
    @MockBean
    private LoginUserUseCase loginUserUseCase;

    @MockBean
    private AuthClientAdapter authClientAdapter;

    @Test
    void shouldLoginAndSetCookie() throws Exception {
        var loginResponse = LoginResponse.builder()
                .accessToken("fakeAccessToken")
                .refreshToken("fakeRefreshToken")
                .expiresInMinutes(60)
                .build();

        Mockito.when(loginUserUseCase.login(any(LoginRequest.class)))
                .thenReturn(loginResponse);

        mockMvc.perform(post("/api/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"kminchelle\", \"password\":\"0lelplR\"}"))
                .andExpect(status().isOk())
                .andExpect(cookie().value("accessToken", "fakeAccessToken"))
                .andExpect(jsonPath("$.accessToken").value("fakeAccessToken"))
                .andExpect(jsonPath("$.refreshToken").value("fakeRefreshToken"))
                .andExpect(jsonPath("$.expiresInMinutes").value(60));
    }

    @Test
    void shouldReturnMeUsingAuthorizationHeader() throws Exception {
        Map<String, Object> mockResponse = Map.of("username", "kminchelle", "role", "USER");

        Mockito.when(loginUserUseCase.me("Bearer fakeHeaderToken"))
                .thenReturn(mockResponse);

        mockMvc.perform(get("/api/me")
                        .header("Authorization", "Bearer fakeHeaderToken"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("kminchelle"))
                .andExpect(jsonPath("$.role").value("USER"));
    }

    @Test
    void shouldReturnMeUsingCookieToken() throws Exception {
        Map<String, Object> mockResponse = Map.of("username", "cookieUser", "role", "ADMIN");

        Mockito.when(loginUserUseCase.me("Bearer fakeCookieToken"))
                .thenReturn(mockResponse);

        mockMvc.perform(get("/api/me")   // 👈 también aquí get
                        .cookie(new Cookie("accessToken", "fakeCookieToken")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("cookieUser"))
                .andExpect(jsonPath("$.role").value("ADMIN"));
    }

}