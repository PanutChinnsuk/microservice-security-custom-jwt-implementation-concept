package com.panut.micro.sessionservice.api.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionCreateResponse {
    private String accessToken;



    @JsonIgnore
    public static SessionCreateResponse toResponse(String any) {
        return new SessionCreateResponse(any);
    }

}
