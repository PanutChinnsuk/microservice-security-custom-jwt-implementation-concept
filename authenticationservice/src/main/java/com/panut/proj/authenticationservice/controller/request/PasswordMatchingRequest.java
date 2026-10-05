package com.panut.proj.authenticationservice.controller.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PasswordMatchingRequest {
    private String rawPassword;
    private String hashedPassword;
}
