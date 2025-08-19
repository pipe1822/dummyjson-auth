package co.telefonica.dummyjsonauth.auth.web;

import co.telefonica.dummyjsonauth.auth.application.usecase.LoginUserUseCase;
import co.telefonica.dummyjsonauth.auth.dto.LoginRequest;
import co.telefonica.dummyjsonauth.auth.dto.LoginResponse;
import co.telefonica.dummyjsonauth.auth.infrastructure.http.AuthClientAdapter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {
    private final LoginUserUseCase loginUserUseCase;


    public AuthController(AuthClientAdapter authClientAdapter, LoginUserUseCase loginUserUseCase) {
        this.loginUserUseCase = loginUserUseCase;

    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req, HttpServletResponse servletResponse) {
        var response = loginUserUseCase.login(req);

        ResponseCookie cookie = ResponseCookie.from("accessToken", response.getAccessToken())
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(Duration.ofMinutes(response.getExpiresInMinutes()))
                .build();

        servletResponse.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return ResponseEntity.ok(response);
    }


    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> me(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @CookieValue(value = "accessToken", required = false) String cookieToken) {
        String token = (authorization != null) ? authorization.replace("Bearer ", "") : cookieToken;
        var response = loginUserUseCase.me("Bearer " + token);
        return ResponseEntity.ok(response);
    }

}
