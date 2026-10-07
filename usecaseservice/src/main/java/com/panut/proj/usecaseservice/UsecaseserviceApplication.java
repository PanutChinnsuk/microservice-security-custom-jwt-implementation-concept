package com.panut.proj.usecaseservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.r2dbc.autoconfigure.R2dbcAutoConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(exclude = {
		R2dbcAutoConfiguration.class
})
public class UsecaseserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UsecaseserviceApplication.class, args);
	}


	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {
			System.out.println("Use case application started/////////");
		};
	}

}
