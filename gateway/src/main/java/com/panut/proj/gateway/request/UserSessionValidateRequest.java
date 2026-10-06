package com.panut.proj.gateway.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserSessionValidateRequest {
    @NotBlank
    private String currentUserId;

    @NotBlank
    private String sessionId;

    @NotBlank
    private String clientAddress;
}
