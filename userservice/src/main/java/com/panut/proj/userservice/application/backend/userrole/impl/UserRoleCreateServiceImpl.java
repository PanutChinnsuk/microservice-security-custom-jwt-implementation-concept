package com.panut.proj.userservice.application.backend.userrole.impl;

import com.panut.micro.micronaughti.exception.BusinessException;
import com.panut.proj.userservice.application.backend.user.query.UserFinder;
import com.panut.proj.userservice.application.backend.userrole.UserRoleEntityManager;
import com.panut.proj.userservice.application.backend.userrole.results.UserRoleCreatedResult;
import com.panut.proj.userservice.application.backend.userrole.service.UserRoleCreateService;
import com.panut.proj.userservice.application.backend.userrole.validator.UserRoleValidator;
import com.panut.proj.userservice.application.backend.userroletype.query.UserRoleTypeFinder;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRole;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@Slf4j
public class UserRoleCreateServiceImpl implements UserRoleCreateService {
    private final UserRoleEntityManager userRoleEntityManager;
    private final UserRoleTypeFinder userRoleTypeFinder;
    private final UserRoleValidator userRoleValidator;
    private final UserFinder userFinder;

    public UserRoleCreateServiceImpl(UserRoleEntityManager userRoleEntityManager,
                                     UserRoleTypeFinder userRoleTypeFinder,
                                     UserRoleValidator userRoleValidator,
                                     UserFinder userFinder) {
        this.userRoleEntityManager = userRoleEntityManager;
        this.userRoleTypeFinder = userRoleTypeFinder;
        this.userRoleValidator = userRoleValidator;
        this.userFinder = userFinder;
    }


    @Override
    public Mono<UserRoleCreatedResult> createUserRole(final String userId,
                                                      final UserRoleEnum userRoleEnum) {
        return userFinder.findGenericUserByUserId(userId)
                .flatMap(u -> userRoleValidator.validateDuplicateRole(u, userRoleEnum))
                .then(userRoleTypeFinder.findForAddingUserRole(userRoleEnum))
                .flatMap(a -> userRoleEntityManager
                        .save(UserRole.builder()
                                .userId(userId)
                                .userRoleTypeId(a.getUserRoleTypeId())
                                .build()))
                .then(Mono.just(new UserRoleCreatedResult(userId, userRoleEnum)))
                .doOnSuccess(a -> log.info("Created user role."))
                .doOnError(e -> log.error("Failed to create user role. " +
                        e.getLocalizedMessage()));




    }

    @Override
    public Mono<Void> addDefaultRole(final User user) {
        return userRoleTypeFinder.findForAddingUserRole(UserRoleEnum.USER)
                .flatMap(a ->
                    userRoleEntityManager.save(
                            UserRole.builder()
                                    .userId(user.getId())
                                    .userRoleTypeId(a.getUserRoleTypeId())
                                    .build())
                ).then();
    }
}
