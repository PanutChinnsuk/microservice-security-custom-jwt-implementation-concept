package com.panut.micro.sessionservice.application.backend.impl;

import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenBuilder;
import com.panut.micro.sessionservice.application.backend.UserSessionEntityManager;
import com.panut.micro.sessionservice.application.backend.service.UserSessionCreateService;
import com.panut.micro.sessionservice.application.config.SessionConfig;
import com.panut.micro.sessionservice.application.jwt.AccessTokenBuilder;
import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@Transactional
@Slf4j
public class UserSessionCreateServiceImpl implements UserSessionCreateService {
    private final UserSessionEntityManager userSessionEntityManager;
    private final SessionConfig sessionConfig;
    private final AccessTokenBuilder accessTokenBuilder;

    public UserSessionCreateServiceImpl(UserSessionEntityManager userSessionEntityManager,
                                        SessionConfig sessionConfig,
                                        AccessTokenBuilder accessTokenBuilder) {
        this.userSessionEntityManager = userSessionEntityManager;
        this.sessionConfig = sessionConfig;
        this.accessTokenBuilder = accessTokenBuilder;
    }




    @Override
    public Mono<String> createUserSession(final String userId,
                                          final String clientAddress,
                                          final List<String> userAuthorities) {
        return userSessionEntityManager
                .save(UserSession.builder()
                        .userId(userId)
                        .expiresAt(sessionConfig.getAccessExpiry())
                        .clientAddress(clientAddress)
                        .build())
                .map(a -> accessTokenBuilder.accessToken(a,
                        userAuthorities))
                .doOnSuccess(a -> log.info("Created user session."))
                .doOnError(e -> log.error("Failed to create user session. {}",
                        e.getLocalizedMessage()));
    }
}
