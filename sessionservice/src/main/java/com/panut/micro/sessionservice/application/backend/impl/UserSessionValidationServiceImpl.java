package com.panut.micro.sessionservice.application.backend.impl;

import com.panut.micro.sessionservice.api.response.SessionValidatedResponse;
import com.panut.micro.sessionservice.application.backend.query.UserSessionFinder;
import com.panut.micro.sessionservice.application.backend.service.UserSessionValidationService;
import com.panut.micro.sessionservice.application.backend.validator.UserSessionValidator;
import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
@Transactional
@Slf4j
public class UserSessionValidationServiceImpl implements UserSessionValidationService {
    private final UserSessionFinder userSessionFinder;
    private final UserSessionValidator userSessionValidator;

    public UserSessionValidationServiceImpl(UserSessionFinder userSessionFinder,
                                            UserSessionValidator userSessionValidator) {
        this.userSessionFinder = userSessionFinder;
        this.userSessionValidator = userSessionValidator;
    }


    @Override
    public Mono<SessionValidatedResponse> validateUserSession(String sessionId,
                                                              String currentUserId,
                                                              String clientAddress) {
        return userSessionFinder
                .findGeneric(sessionId)
                .flatMap(a -> userSessionValidator
                        .validate(a, clientAddress, currentUserId)
                        .thenReturn(a))
                .map(SessionValidatedResponse::toResponse)
                .doOnSuccess(a -> log.info("Validated user session."))
                .doOnError(e -> log.error("Failed to validate user session. {}",
                        e.getLocalizedMessage()));

    }
}
