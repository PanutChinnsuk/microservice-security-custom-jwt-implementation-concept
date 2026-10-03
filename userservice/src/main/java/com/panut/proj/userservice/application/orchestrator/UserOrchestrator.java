package com.panut.proj.userservice.application.orchestrator;

import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.application.backend.user.service.UserCreateService;
import com.panut.proj.userservice.infrastructure.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class UserOrchestrator {
    private final UserCreateService userCreateService;

    public UserOrchestrator(UserCreateService userCreateService) {
        this.userCreateService = userCreateService;
    }


    public Mono<UserResponseBody> createUser(final String username,
                                             final String userPassword) {
        return userCreateService.createUser(userPassword, userPassword)
                .map(User::toResponse);
    }
}
