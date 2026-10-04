package com.panut.micro.sessionservice;

import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import com.panut.micro.sessionservice.infrastructure.repository.UserSessionRepository;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.ReactiveUserDetailsServiceAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.r2dbc.core.DatabaseClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class,
ReactiveUserDetailsServiceAutoConfiguration.class})
public class SessionserviceApplication {


	public static void main(String[] args) {
		SpringApplication.run(SessionserviceApplication.class, args);
	}


	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {



			System.out.println("Session service started////////////");
		};
	}
}
