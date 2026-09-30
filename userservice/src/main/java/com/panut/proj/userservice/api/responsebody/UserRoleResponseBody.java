package com.panut.proj.userservice.api.responsebody;

import com.panut.proj.userservice.core.UserRoleEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRoleResponseBody {
    private String userId;
    private UserRoleEnum userRoleEnum;





}
