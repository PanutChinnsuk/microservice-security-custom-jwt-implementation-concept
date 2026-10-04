package com.panut.proj.authenticationservice.controller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserSessionValidateRequest {
    @NotBlank
    private String currentUserId;

    @NotBlank
    private String sessionId;

    @NotBlank
    private String clientAddress;
}
