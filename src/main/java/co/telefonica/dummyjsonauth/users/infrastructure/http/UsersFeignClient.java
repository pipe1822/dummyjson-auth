package co.telefonica.dummyjsonauth.users.infrastructure.http;

import co.telefonica.dummyjsonauth.users.dto.UsersResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "dummyUsersClient", url = "https://dummyjson.com")
public interface UsersFeignClient {

    @GetMapping("/users")
    UsersResponse getUsers(@RequestParam(defaultValue = "0") int skip,
                           @RequestParam(defaultValue = "30") int limit);
}