package com.panut.proj.userservice.application.backend.user.query;

import com.panut.proj.userservice.api.responsebody.UserLoginResponseBody;
import com.panut.proj.userservice.infrastructure.model.User;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.List;

@AllArgsConstructor
public class UserAuthorityQuery {
    private User user;
    private List<String> authorities;


    public UserLoginResponseBody toLoginResponse() {
        return new UserLoginResponseBody(user.getId(),
                user.getUsername(), user.getPasswordHash(),
                authorities);
    }
}
