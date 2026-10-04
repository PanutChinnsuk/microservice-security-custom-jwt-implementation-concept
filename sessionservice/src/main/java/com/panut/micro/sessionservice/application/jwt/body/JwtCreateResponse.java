package com.panut.micro.sessionservice.application.jwt.body;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtCreateResponse {
    private String jwtKey;
    private String jwtToken;
}
