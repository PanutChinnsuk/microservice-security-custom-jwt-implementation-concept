package com.panut.proj.userservice.application.backend.user.service;

import com.panut.proj.userservice.api.responsebody.UserLoginResponseBody;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.application.backend.user.query.UserAuthorityQuery;
import com.panut.proj.userservice.application.backend.user.query.UserFinder;
import com.panut.proj.userservice.infrastructure.model.User;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserInternalQueryService {
    private final UserFinder userFinder;

    public UserInternalQueryService(UserFinder userFinder) {
        this.userFinder = userFinder;
    }

    public Mono<UserLoginResponseBody> getForLogin(String username) {
        return userFinder.findUserByUsernameWithAuthorities(username)
                .map(UserAuthorityQuery::toLoginResponse);
    }

    public Mono<UserResponseBody> findByUsername(String username) {
        return userFinder.findGenericUserByUsername(username)
                .map(User::toResponse);
    }


    public Mono<UserResponseBody> findByUserId(String userId) {
        return userFinder.findGenericUserByUserId(userId)
                .map(User::toResponse);
    }
}
