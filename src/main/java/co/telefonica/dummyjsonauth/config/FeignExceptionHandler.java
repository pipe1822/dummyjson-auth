package co.telefonica.dummyjsonauth.config;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.charset.StandardCharsets;

@RestControllerAdvice
public class FeignExceptionHandler {

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<String> handleFeign(FeignException ex) {
        HttpStatus status = HttpStatus.valueOf(ex.status());
        String body = ex.responseBody()
                .map(bb -> StandardCharsets.UTF_8.decode(bb).toString())
                .orElse(ex.getMessage());
        return ResponseEntity.status(status).body(body);
    }
}
