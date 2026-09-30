package com.panut.proj.userservice.application.backend.userrole.validator;

import com.panut.micro.exceptionhandler.exception.BusinessException;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.repository.UserRoleRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class UserRoleValidator {
    private final UserRoleRepository userRoleRepository;

    public UserRoleValidator(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }


    public Mono<Void> validateDuplicateRole(final User user,
                                            final UserRoleEnum addingRoleEnum) {
        return userRoleRepository
                .alreadyExists(addingRoleEnum, user.getId())
                .flatMap(a -> Mono.<Void>error(new BusinessException(
                        "User already have this role")));


    }
}
