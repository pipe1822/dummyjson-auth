package co.telefonica.dummyjsonauth.auth.application.usecase;

import co.telefonica.dummyjsonauth.auth.domain.ports.AuthPort;
import co.telefonica.dummyjsonauth.auth.domain.repository.LoginLogRepositoryPort;
import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import co.telefonica.dummyjsonauth.logging.domain.LoginLog;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;


@Service
@AllArgsConstructor
public class LoginUserUseCase {

    private final LoginLogRepositoryPort loginLogRepositoryPort;
    private final AuthPort authPort;

    public LoginResponse login(LoginRequest request) {
        var response = authPort.login(request).getBody();

        if (response == null) {
            throw new IllegalStateException("El servicio de autenticación devolvió una respuesta vacía");
        }

        response.setTokenType(Objects.requireNonNullElse(response.getTokenType(), "Bearer"));
        response.setExpiresInMinutes(Objects.requireNonNullElse(response.getExpiresInMinutes(), 60));

        var log = LoginLog.builder()
                .username(request.username())
                .accessToken(response.getAccessToken())
                .refreshToken(response.getRefreshToken())
                .build();

        loginLogRepositoryPort.save(log);

        return response;
    }

    public Map<String, Object> me(String authorizationHeader) {
        var response = authPort.me(authorizationHeader).getBody();

        if (response == null) {
            throw new IllegalStateException("El servicio de autenticación devolvió respuesta vacía en 'me'");
        }
        return response;
    }

}
