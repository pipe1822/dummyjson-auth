package co.Telefonica.dummyjsonauth.auth.application.usecase;

import co.telefonica.dummyjsonauth.auth.application.usecase.LoginUserUseCase;
import co.telefonica.dummyjsonauth.auth.domain.ports.AuthPort;
import co.telefonica.dummyjsonauth.auth.domain.repository.LoginLogRepositoryPort;
import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import co.telefonica.dummyjsonauth.logging.domain.LoginLog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoginUserUseCaseTest {

    private LoginLogRepositoryPort loginLogRepositoryPort;
    private AuthPort authPort;
    private LoginUserUseCase loginUserUseCase;

    @BeforeEach
    void setUp() {
        loginLogRepositoryPort = Mockito.mock(LoginLogRepositoryPort.class);
        authPort = Mockito.mock(AuthPort.class);
        loginUserUseCase = new LoginUserUseCase(loginLogRepositoryPort, authPort);
    }


    @Test
    void shouldLoginAndSaveLog() {
        LoginRequest request = new LoginRequest("kminchelle", "password");
        LoginResponse response = LoginResponse.builder()
                .accessToken("fakeAccess")
                .refreshToken("fakeRefresh")
                .build();

        when(authPort.login(request)).thenReturn(ResponseEntity.ok(response));

        LoginResponse result = loginUserUseCase.login(request);

        assertEquals("fakeAccess", result.getAccessToken());
        assertEquals("fakeRefresh", result.getRefreshToken());
        assertEquals("Bearer", result.getTokenType());
        assertEquals(60, result.getExpiresInMinutes());

        ArgumentCaptor<LoginLog> logCaptor = ArgumentCaptor.forClass(LoginLog.class);
        verify(loginLogRepositoryPort).save(logCaptor.capture());
        LoginLog savedLog = logCaptor.getValue();
        assertEquals("kminchelle", savedLog.getUsername());
        assertEquals("fakeAccess", savedLog.getAccessToken());
    }

    @Test
    void shouldThrowWhenLoginResponseIsNull() {

        LoginRequest request = new LoginRequest("user", "pass");
        when(authPort.login(request)).thenReturn(ResponseEntity.ok(null));

        assertThrows(IllegalStateException.class, () -> loginUserUseCase.login(request));
        verifyNoInteractions(loginLogRepositoryPort);
    }

    @Test
    void shouldCallMeSuccessfully() {

        Map<String, Object> response = Map.of("username", "kminchelle", "role", "USER");
        when(authPort.me("Bearer fakeToken")).thenReturn(ResponseEntity.ok(response));

        Map<String, Object> result = loginUserUseCase.me("Bearer fakeToken");

        assertEquals("kminchelle", result.get("username"));
        assertEquals("USER", result.get("role"));
    }

    @Test
    void shouldThrowWhenMeResponseIsNull() {
        when(authPort.me("Bearer badToken")).thenReturn(ResponseEntity.ok(null));
        assertThrows(IllegalStateException.class, () -> loginUserUseCase.me("Bearer badToken"));
    }
}