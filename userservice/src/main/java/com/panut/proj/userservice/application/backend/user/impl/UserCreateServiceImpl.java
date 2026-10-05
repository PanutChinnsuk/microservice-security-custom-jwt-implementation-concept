package com.panut.proj.userservice.application.backend.user.impl;


import com.panut.micro.micronaughti.exception.Unauthorized;
import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import com.panut.micro.servicemaps.paths.EncoderService;
import com.panut.proj.userservice.api.request.UserPasswordToHashRequest;
import com.panut.proj.userservice.application.backend.user.UserEntityManager;
import com.panut.proj.userservice.application.backend.user.service.UserCreateService;
import com.panut.proj.userservice.application.backend.user.validator.UserDuplicateValidator;
import com.panut.proj.userservice.application.backend.userrole.service.UserRoleCreateService;
import com.panut.proj.userservice.infrastructure.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Service
@Slf4j
public class UserCreateServiceImpl implements UserCreateService {
    private final UserEntityManager userEntityManager;
    private final UserRoleCreateService userRoleCreateService;
    private final WebClient webClient;
    private final UserDuplicateValidator userDuplicateValidator;


    public UserCreateServiceImpl(UserEntityManager userEntityManager,
                                 WebClient webClient,
                                 UserRoleCreateService userRoleCreateService,
                                 UserDuplicateValidator userDuplicateValidator) {
        this.userEntityManager = userEntityManager;
        this.userRoleCreateService = userRoleCreateService;
        this.webClient = webClient;
        this.userDuplicateValidator = userDuplicateValidator;


    }



    @Override
    public Mono<User> createUser(final String username,
                                 final String userPassword) {

        return userDuplicateValidator.validateDuplicate(username)
                .then(webClient
                        .post()
                        .uri(EncoderService.hash)
                        .bodyValue(new UserPasswordToHashRequest(userPassword))
                        .retrieve()
                        .bodyToMono(String.class))
                .flatMap(hashed -> userEntityManager
                        .save(User.builder()
                                .username(username)
                                .passwordHash(hashed)
                                .build()))
                .flatMap(a -> userRoleCreateService
                        .addDefaultRole(a)
                        .thenReturn(a))
                .doOnSuccess(a -> log.info("Created user."))
                .doOnError(a -> log.error("Failed to create user. " +
                        a.getLocalizedMessage()));
    }
}
