package com.panut.micro.sessionservice.api.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserSessionCreateRequest {
    @NotBlank
    private String userId;

    @NotBlank
    private String clientAddress;




}
