package com.panut.micro.sessionservice.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class UserSessionCreateRequest {
    @NotBlank
    private String userId;

    @NotBlank
    private String clientAddress;


    @NotEmpty
    private List<String> userAuthorities;




}
