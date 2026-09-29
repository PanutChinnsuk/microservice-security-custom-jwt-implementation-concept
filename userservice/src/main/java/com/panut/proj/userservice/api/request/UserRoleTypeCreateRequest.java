package com.panut.proj.userservice.api.request;

import com.panut.proj.userservice.core.UserRoleEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRoleTypeCreateRequest {
    @NotNull
    private UserRoleEnum userRoleEnum;
}
