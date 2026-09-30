package com.panut.proj.userservice.application.backend.user.service;

import com.panut.proj.userservice.infrastructure.model.User;
import reactor.core.publisher.Mono;

public interface UserCreateService {
    Mono<User> createUser(final String username,
                          final String userPassword);
}
