package co.telefonica.dummyjsonauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DummyjsonAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(DummyjsonAuthApplication.class, args);
	}

}
