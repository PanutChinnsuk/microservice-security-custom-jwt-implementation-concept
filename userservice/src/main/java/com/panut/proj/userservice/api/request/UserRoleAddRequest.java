package com.panut.proj.userservice.api.request;

import com.panut.proj.userservice.core.UserRoleEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class UserRoleAddRequest {
    @NotNull
    private String userId;

    @NotNull
    private UserRoleEnum userRoleEnum;
}
