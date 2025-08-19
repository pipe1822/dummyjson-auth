package co.telefonica.dummyjsonauth.users.application.usecase;

import co.telefonica.dummyjsonauth.users.dto.UsersResponse;
import co.telefonica.dummyjsonauth.users.infrastructure.http.UsersFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetUsersUseCase {

    private final UsersFeignClient usersFeignClient;

    public UsersResponse execute(int skip, int limit) {
        return usersFeignClient.getUsers(skip, limit);
    }
}
