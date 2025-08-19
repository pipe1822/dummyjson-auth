package co.telefonica.dummyjsonauth.users.web;

import co.telefonica.dummyjsonauth.users.application.usecase.GetUsersUseCase;
import co.telefonica.dummyjsonauth.users.dto.UsersResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UsersController {
    private final GetUsersUseCase getUsersUseCase;

    @GetMapping
    public ResponseEntity<UsersResponse> getUsers(
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "30") int limit) {
        return ResponseEntity.ok(getUsersUseCase.execute(skip, limit));
    }

    }
