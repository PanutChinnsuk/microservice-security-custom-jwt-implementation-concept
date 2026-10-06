package com.panut.micro.ratelimitingservice;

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
	private final ReactiveRedisTemplate<String, String> template;

	public RatelimitingserviceApplication(ReactiveRedisTemplate<String, String> template) {
		this.template = template;
	}


	public static void main(String[] args) {
		SpringApplication.run(RatelimitingserviceApplication.class, args);
	}



	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {
			String ass = "shit";

			template.opsForValue().set(ass, ass).subscribe();

			Mono<Boolean> t = template
					.hasKey(ass)
							.map(a -> {
								System.out.println(a);

								return a;
							});

			t.subscribe();

			System.out.println("Rate limiting started////////////////");
		};
	}

}
