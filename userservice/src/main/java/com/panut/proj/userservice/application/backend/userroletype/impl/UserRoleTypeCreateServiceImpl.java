package com.panut.proj.userservice.application.backend.userroletype.impl;

import com.panut.proj.userservice.application.backend.userroletype.UserRoleTypeEntityManager;
import com.panut.proj.userservice.application.backend.userroletype.service.UserRoleTypeCreateService;
import com.panut.proj.userservice.application.backend.userroletype.validator.UserRoleTypeValidator;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class UserRoleTypeCreateServiceImpl implements UserRoleTypeCreateService {
    private final UserRoleTypeEntityManager userRoleTypeEntityManager;
    private final UserRoleTypeValidator userRoleTypeValidator;

    public UserRoleTypeCreateServiceImpl(UserRoleTypeEntityManager userRoleTypeEntityManager,
                                         UserRoleTypeValidator userRoleTypeValidator) {
        this.userRoleTypeEntityManager = userRoleTypeEntityManager;
        this.userRoleTypeValidator = userRoleTypeValidator;
    }

    @Override
    public Mono<UserRoleType> createUserRoleType(final UserRoleEnum userRoleEnum) {
        return userRoleTypeValidator.validateDuplicate(userRoleEnum)
                .switchIfEmpty(userRoleTypeEntityManager.save(
                        UserRoleType.builder()
                                .userRoleEnum(userRoleEnum)
                                .build()
                ))
                .doOnSuccess(a -> log.info("Created user role type."))
                .doOnError(a -> log.info("Failed to create user role type. " +
                        a.getLocalizedMessage()));


    }
}
