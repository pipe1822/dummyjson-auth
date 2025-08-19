package co.telefonica.dummyjsonauth.logging.infrastructure.jpa;

import co.telefonica.dummyjsonauth.auth.domain.repository.LoginLogRepositoryPort;
import co.telefonica.dummyjsonauth.logging.domain.LoginLog;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LoginLogRepositoryAdapter implements LoginLogRepositoryPort {
    private final LoginLogRepository loginLogRepository;

    @Override
    public LoginLog save(LoginLog loginLog) {
        return loginLogRepository.save(loginLog);
    }
}
