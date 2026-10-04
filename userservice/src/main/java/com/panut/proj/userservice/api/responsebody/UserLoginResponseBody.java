package com.panut.proj.userservice.api.responsebody;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginResponseBody {
    private String userId;
    private String username;
    private String passwordHash;


}
