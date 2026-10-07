package com.panut.proj.userservice;

import com.panut.micro.micronaughti.json.JsonSerializer;
import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import com.panut.micro.micronaughti.services.config.SessionApiKey;
import com.panut.micro.micronaughti.services.signature.ServiceJwtSignature;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import com.panut.proj.userservice.infrastructure.repository.UserRepository;
import com.panut.proj.userservice.infrastructure.repository.UserRoleRepository;
import com.panut.proj.userservice.infrastructure.repository.UserRoleTypeRepository;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.ReactiveUserDetailsServiceAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;

import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;


@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class,
ReactiveUserDetailsServiceAutoConfiguration.class})
@EnableScheduling
public class UserserviceApplication {
	private final UserRoleRepository userRoleRepository;

	public UserserviceApplication(UserRoleRepository userRoleRepository) {
		this.userRoleRepository = userRoleRepository;
	}

	public static void main(String[] args) {


		SpringApplication.run(UserserviceApplication.class, args);
	}




	@Bean
	public CommandLineRunner commandLineRunner(KafkaTemplate<String, UserResponseBody> template) {
		return args -> {
			Flux<String> st = userRoleRepository.findAllUserRoles(
					"a40f29d2-115f-41bc-8ff6-e9738636e7de"
			).doOnNext(a -> System.out.println(a));

			st.subscribe();
			System.out.println("User service started//////////");
		};
	}

}
