package co.telefonica.dummyjsonauth.auth.infrastructure.http;

import co.telefonica.dummyjsonauth.auth.domain.ports.AuthPort;
import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@AllArgsConstructor
public class AuthClientAdapter  implements AuthPort {

    private final AuthClient authClient;

    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest request) {
        var upstream = authClient.login(request);
        List<String> cookies = upstream.getHeaders().getOrEmpty(HttpHeaders.SET_COOKIE);
        HttpHeaders out = new HttpHeaders();
        if (!cookies.isEmpty()) {
            out.put(HttpHeaders.SET_COOKIE, cookies);
        }

        return new ResponseEntity<>(upstream.getBody(), out, upstream.getStatusCode());

    }

    @Override
    public ResponseEntity<Map<String, Object>> me(String cookie) {
        var upstream = authClient.me(cookie);
        return ResponseEntity.status(upstream.getStatusCode())
                .body(upstream.getBody());
    }

}
