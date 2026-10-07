package com.panut.proj.authenticationservice.controller.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginResponseBody {
    private String userId;
    private String username;
    private String passwordHash;
    private List<String> userAuthorities;


}
