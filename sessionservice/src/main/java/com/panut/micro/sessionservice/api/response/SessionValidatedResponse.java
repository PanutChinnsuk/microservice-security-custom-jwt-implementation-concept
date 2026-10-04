package com.panut.micro.sessionservice.api.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.panut.micro.sessionservice.infrastructure.model.ValidatedSession;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionValidatedResponse {
    private String sessionId;



    @JsonIgnore
    public static SessionValidatedResponse toResponse(ValidatedSession session) {
        return new SessionValidatedResponse(session.getId());
    }
}
