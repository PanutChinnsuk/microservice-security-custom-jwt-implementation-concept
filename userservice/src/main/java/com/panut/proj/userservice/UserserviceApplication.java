package com.panut.proj.userservice;

import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import com.panut.proj.userservice.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import reactor.core.publisher.Mono;

@SpringBootApplication
public class UserserviceApplication {
	private final UserRoleTypeRepository userRoleTypeRepository;

	public UserserviceApplication(UserRoleTypeRepository userRoleTypeRepository) {
		this.userRoleTypeRepository = userRoleTypeRepository;
	}


	public static void main(String[] args) {


		SpringApplication.run(UserserviceApplication.class, args);
	}




	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {



			System.out.println("User service started//////////");
		};
	}

}
