package com.panut.micro.sessionservice.application.backend.validator;

import com.panut.micro.micronaughti.exception.BusinessException;
import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import com.panut.micro.sessionservice.infrastructure.model.ValidatedSession;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import java.time.LocalDateTime;

@Component
public class UserSessionValidator {



    public Mono<Void> validate(ValidatedSession session,
                                      String clientAddress,
                                      String currentUserId) {
        return Mono.fromRunnable(() -> {
            if (!session.getExpiresAt().isAfter(LocalDateTime.now()))
                throw new BusinessException("Expired user session");
            if (!session.getUserId().equals(currentUserId))
                throw new BusinessException("User session does not belong to current user.");
            if (!session.getClientAddress().equals(clientAddress))
                throw new BusinessException("User session client address mismatched.");
            if (session.getRevoked())
                throw new BusinessException("Revoked user session.");


        }).subscribeOn(Schedulers.boundedElastic())
                .then();

    }
}
