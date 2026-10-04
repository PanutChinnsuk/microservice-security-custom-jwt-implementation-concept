package com.panut.proj.authenticationservice.controller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSessionCreateRequest {
    @NotBlank
    private String userId;

    @NotBlank
    private String clientAddress;




}
