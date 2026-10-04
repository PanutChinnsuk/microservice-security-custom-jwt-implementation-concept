package com.panut.micro.sessionservice.application.backend;

import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import com.panut.micro.sessionservice.infrastructure.repository.UserSessionRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserSessionEntityManager {
    private final UserSessionRepository userSessionRepository;

    public UserSessionEntityManager(UserSessionRepository userSessionRepository) {
        this.userSessionRepository = userSessionRepository;
    }




    public Mono<UserSession> save(final UserSession userSession) {
        return userSessionRepository.save(userSession);
    }
}
