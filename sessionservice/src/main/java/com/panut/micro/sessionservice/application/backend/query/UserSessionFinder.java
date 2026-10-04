package com.panut.micro.sessionservice.application.backend.query;

import com.panut.micro.micronaughti.exception.NotFound;
import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import com.panut.micro.sessionservice.infrastructure.repository.UserSessionRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserSessionFinder {
    private final UserSessionRepository userSessionRepository;

    public UserSessionFinder(UserSessionRepository userSessionRepository) {
        this.userSessionRepository = userSessionRepository;
    }


    public Mono<UserSession> findGeneric(String sessionId) {
        return userSessionRepository
                .findById(sessionId)
                .switchIfEmpty(Mono.<UserSession>error(
                        () -> new NotFound("user session not found by id for" +
                                " generic purpose.")
                ));
    }
}
