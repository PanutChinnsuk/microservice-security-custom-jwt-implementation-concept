package com.panut.proj.userservice.application.backend.userroletype.service;

import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;


public interface UserRoleTypeCreateService {
    Mono<UserRoleType> createUserRoleType(final UserRoleEnum userRoleEnum);
}
