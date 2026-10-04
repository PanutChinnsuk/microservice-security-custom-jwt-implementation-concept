package com.panut.micro.sessionservice.api.request;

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
