package com.panut.proj.userservice.application.backend.user.impl;

import com.panut.proj.userservice.application.backend.user.UserEntityManager;
import com.panut.proj.userservice.application.backend.user.service.UserCreateService;
import com.panut.proj.userservice.infrastructure.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class UserCreateServiceImpl implements UserCreateService {
    private final UserEntityManager userEntityManager;
    private final WebClient webClient;

    public UserCreateServiceImpl(UserEntityManager userEntityManager,
                                 WebClient webClient) {
        this.userEntityManager = userEntityManager;
        this.webClient = webClient;
    }



    @Override
    public Mono<User> createUser(final String username,
                                 final String userPassword) {
        return webClient
                .post()
                .uri("lb://ENCODERSERVICE/encode/hash/{any}", userPassword)
                .retrieve()
                .bodyToMono(String.class)
                .flatMap(hashed -> userEntityManager
                        .save(User.builder()
                                .username(username)
                                .passwordHash(hashed)
                                .build()))
                .doOnSuccess(a -> log.info("Created user."))
                .doOnError(a -> log.error("Failed to create user. " +
                        a.getLocalizedMessage()));
    }
}
