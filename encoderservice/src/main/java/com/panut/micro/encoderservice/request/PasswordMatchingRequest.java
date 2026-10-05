package com.panut.micro.encoderservice.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PasswordMatchingRequest {
    @NotBlank
    private String rawPassword;

    @NotBlank
    private String hashedPassword;
}
