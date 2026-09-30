package com.panut.proj.userservice.application.backend.userrole.results;

import com.panut.proj.userservice.api.responsebody.UserRoleResponseBody;
import com.panut.proj.userservice.core.UserRoleEnum;

import java.util.UUID;

public record UserRoleCreatedResult(String userId, UserRoleEnum userRoleEnum) {



    public UserRoleResponseBody toResponse() {
        return new UserRoleResponseBody(userId, userRoleEnum);
    }
}
