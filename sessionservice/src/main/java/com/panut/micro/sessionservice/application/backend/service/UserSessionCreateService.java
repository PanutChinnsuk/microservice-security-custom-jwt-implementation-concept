package com.panut.micro.sessionservice.application.backend.service;

import reactor.core.publisher.Mono;

import java.util.List;


public interface UserSessionCreateService {
    Mono<String> createUserSession(final String userId,
                                   final String clientAddress,
                                   final List<String> userAuthorities);
}
