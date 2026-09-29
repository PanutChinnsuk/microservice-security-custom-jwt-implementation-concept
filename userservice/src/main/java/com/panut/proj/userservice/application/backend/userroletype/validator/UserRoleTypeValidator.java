package com.panut.proj.userservice.application.backend.userroletype.validator;

import com.panut.micro.exceptionhandler.exception.Conflict;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import com.panut.proj.userservice.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserRoleTypeValidator {
    private final UserRoleTypeRepository userRoleTypeRepository;

    public UserRoleTypeValidator(UserRoleTypeRepository userRoleTypeRepository) {
        this.userRoleTypeRepository = userRoleTypeRepository;
    }



    public Mono<UserRoleType> validateDuplicate(final UserRoleEnum userRoleEnum) {
         return userRoleTypeRepository.existsByUserRoleEnum(userRoleEnum)
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.<UserRoleType>error(
                                () -> new Conflict(
                                        "User role type already exists.")
                        );
                    }

                    return Mono.empty();
                });
    }
}
