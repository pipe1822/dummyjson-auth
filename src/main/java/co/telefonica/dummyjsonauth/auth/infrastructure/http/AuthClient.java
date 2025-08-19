package co.telefonica.dummyjsonauth.auth.infrastructure.http;

import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.Map;


@FeignClient(name = "dummyjsonAuth", url = "${dummyjson.base-url}")
public interface AuthClient {

    @PostMapping("/auth/login")
    ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request);

    @GetMapping("/auth/me")
    ResponseEntity<Map<String, Object>> me(@RequestHeader("Authorization") String authorizationHeader);

}
