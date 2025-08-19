package co.telefonica.dummyjsonauth.auth.domain.ports;

import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface AuthPort {
    ResponseEntity<LoginResponse> login(LoginRequest request);
    ResponseEntity<Map<String, Object>> me(String authorizationHeader);
}


