package com.panut.micro.sessionservice.application.backend.service;

import com.panut.micro.sessionservice.api.response.SessionValidatedResponse;
import reactor.core.publisher.Mono;

public interface UserSessionValidationService {
    Mono<SessionValidatedResponse> validateUserSession(String sessionId,
                                                       String currentUserId,
                                                       String clientAddress);
}
