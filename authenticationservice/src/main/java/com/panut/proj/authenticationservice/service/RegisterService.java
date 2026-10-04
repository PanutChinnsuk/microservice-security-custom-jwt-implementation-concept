package com.panut.proj.authenticationservice.service;


import com.panut.proj.authenticationservice.controller.request.UserRegisterRequest;
import com.panut.proj.authenticationservice.controller.response.AuthenticatedResponseBody;
import reactor.core.publisher.Mono;

public interface RegisterService {
    Mono<AuthenticatedResponseBody> register(UserRegisterRequest r,
                                             String clientAddress);
}
