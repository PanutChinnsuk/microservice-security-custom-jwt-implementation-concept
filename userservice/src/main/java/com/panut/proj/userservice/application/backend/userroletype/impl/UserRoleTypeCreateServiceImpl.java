package com.panut.proj.userservice.application.backend.userroletype.impl;

import com.panut.proj.userservice.application.backend.userroletype.UserRoleTypeEntityManager;
import com.panut.proj.userservice.application.backend.userroletype.service.UserRoleTypeCreateService;
import com.panut.proj.userservice.application.backend.userroletype.validator.UserRoleTypeValidator;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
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
                ));


    }
}
