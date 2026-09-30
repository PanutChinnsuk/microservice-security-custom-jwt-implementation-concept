package com.panut.proj.userservice.application.backend.userroletype.query;

import com.panut.micro.exceptionhandler.exception.NotFound;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import com.panut.proj.userservice.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserRoleTypeFinder {
    private final UserRoleTypeRepository userRoleTypeRepository;

    public UserRoleTypeFinder(UserRoleTypeRepository userRoleTypeRepository) {
        this.userRoleTypeRepository = userRoleTypeRepository;
    }


    public Mono<UserRoleType> findForAddingUserRole(final UserRoleEnum userRoleEnum) {
        return userRoleTypeRepository
                .findByUserRoleEnum(userRoleEnum)
                .switchIfEmpty(Mono.error(() -> new NotFound("User role type" +
                        " not found by user role enum for adding user role.")));
    }
}
