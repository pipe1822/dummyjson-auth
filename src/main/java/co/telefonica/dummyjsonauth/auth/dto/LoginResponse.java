package co.telefonica.dummyjsonauth.auth.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    String accessToken;
    String refreshToken;
    String tokenType;
    Integer expiresInMinutes;
}
