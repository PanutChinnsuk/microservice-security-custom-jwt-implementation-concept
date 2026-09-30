package com.panut.proj.userservice.application.backend.userrole;

import com.panut.proj.userservice.api.responsebody.UserRoleResponseBody;
import com.panut.proj.userservice.application.backend.userrole.results.UserRoleCreatedResult;
import com.panut.proj.userservice.application.backend.userrole.service.UserRoleCreateService;
import com.panut.proj.userservice.core.UserRoleEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@Transactional
public class UserRoleOrchestrator {
    private final UserRoleCreateService userRoleCreateService;

    public UserRoleOrchestrator(UserRoleCreateService userRoleCreateService) {
        this.userRoleCreateService = userRoleCreateService;
    }


    public Mono<UserRoleResponseBody> addUserRole(final String userId,
                                                  final UserRoleEnum addingRole) {
        return userRoleCreateService
                .createUserRole(userId, addingRole)
                .map(UserRoleCreatedResult::toResponse);
    }
}
