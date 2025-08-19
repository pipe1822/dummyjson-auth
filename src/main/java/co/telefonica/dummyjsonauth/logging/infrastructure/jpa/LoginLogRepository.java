package co.telefonica.dummyjsonauth.logging.infrastructure.jpa;

import co.telefonica.dummyjsonauth.logging.domain.LoginLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginLogRepository extends JpaRepository<LoginLog,Long> {
}
