package com.panut.proj.authenticationservice.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSessionCreateRequest {
    @NotBlank
    private String userId;

    @NotBlank
    private String clientAddress;

    @NotBlank
    @NotEmpty
    private List<String> userAuthorities;



}
