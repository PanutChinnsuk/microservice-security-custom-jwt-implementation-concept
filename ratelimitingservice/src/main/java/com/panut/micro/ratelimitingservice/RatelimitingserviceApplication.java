package com.panut.micro.ratelimitingservice;

import com.panut.micro.ratelimitingservice.service.RateLimitService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.r2dbc.autoconfigure.R2dbcAutoConfiguration;
import org.springframework.boot.security.autoconfigure.ReactiveUserDetailsServiceAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import reactor.core.publisher.Mono;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class,
ReactiveUserDetailsServiceAutoConfiguration.class,
R2dbcAutoConfiguration.class})
public class RatelimitingserviceApplication {
	private final RateLimitService rateLimitService;

	public RatelimitingserviceApplication(RateLimitService rateLimitService) {
		this.rateLimitService = rateLimitService;
	}


	public static void main(String[] args) {
		SpringApplication.run(RatelimitingserviceApplication.class, args);
	}



	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {
			Mono<Boolean> shit = rateLimitService.limit("aaa");
			shit.subscribe();

			System.out.println("Rate limiting started////////////////");
		};
	}

}
