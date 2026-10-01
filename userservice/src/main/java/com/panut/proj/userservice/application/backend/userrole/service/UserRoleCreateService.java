package com.panut.proj.userservice.application.backend.userrole.service;

import com.panut.proj.userservice.application.backend.userrole.results.UserRoleCreatedResult;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRole;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public interface UserRoleCreateService {
    Mono<UserRoleCreatedResult> createUserRole(final String userId,
                                               final UserRoleEnum userRoleEnum);

    Mono<Void> addDefaultRole(final User user);
}
