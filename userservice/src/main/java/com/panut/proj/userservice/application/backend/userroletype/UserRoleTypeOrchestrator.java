package com.panut.proj.userservice.application.backend.userroletype;

import com.panut.proj.userservice.api.responsebody.UserRoleTypeResponseBody;
import com.panut.proj.userservice.application.backend.userroletype.service.UserRoleTypeCreateService;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class UserRoleTypeOrchestrator {
    private final UserRoleTypeCreateService userRoleTypeCreateService;

    public UserRoleTypeOrchestrator(UserRoleTypeCreateService userRoleTypeCreateService) {
        this.userRoleTypeCreateService = userRoleTypeCreateService;
    }


    public Mono<UserRoleTypeResponseBody> insertUserRoleEnum(UserRoleEnum userRoleEnum) {
        return userRoleTypeCreateService
                .createUserRoleType(userRoleEnum)
                .map(a -> a.toResponse());

    }
}
