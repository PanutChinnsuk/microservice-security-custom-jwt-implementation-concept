package com.panut.proj.userservice.application.backend.user.service;

import com.panut.proj.userservice.application.backend.user.query.UserAuthorityQuery;
import com.panut.proj.userservice.infrastructure.model.User;
import reactor.core.publisher.Mono;

public interface UserCreateService {
    Mono<UserAuthorityQuery> createUser(final String username,
                                        final String userPassword);
}
