package com.panut.proj.authenticationservice.service;

import com.panut.proj.authenticationservice.controller.response.AuthenticatedResponseBody;
import reactor.core.publisher.Mono;

public interface LoginService {
    Mono<AuthenticatedResponseBody> login(String username,
                                          String rawPassword,
                                          String clientAddress);
}
