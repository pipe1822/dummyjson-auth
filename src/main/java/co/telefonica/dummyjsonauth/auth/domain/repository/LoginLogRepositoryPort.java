package co.telefonica.dummyjsonauth.auth.domain.repository;

import co.telefonica.dummyjsonauth.logging.domain.LoginLog;

public interface LoginLogRepositoryPort {
    LoginLog save(LoginLog loginLog);
}
