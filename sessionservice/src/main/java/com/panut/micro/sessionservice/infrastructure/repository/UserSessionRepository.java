package com.panut.micro.sessionservice.infrastructure.repository;

import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UserSessionRepository
        extends ReactiveCrudRepository<UserSession, String> {




}
