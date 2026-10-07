package com.panut.proj.authenticationservice.service.impl;

import com.panut.micro.micronaughti.exception.Conflict;
import com.panut.micro.servicemaps.paths.SessionService;
import com.panut.micro.servicemaps.paths.UserService;
import com.panut.proj.authenticationservice.controller.request.UserRegisterRequest;
import com.panut.proj.authenticationservice.controller.request.UserSessionCreateRequest;
import com.panut.proj.authenticationservice.controller.response.AuthenticatedResponseBody;
import com.panut.proj.authenticationservice.controller.response.UserLoginResponseBody;
import com.panut.proj.authenticationservice.controller.response.UserResponseBody;
import com.panut.proj.authenticationservice.service.RegisterService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class RegisterServiceImpl implements RegisterService {
    private final WebClient webClient;

    public RegisterServiceImpl(WebClient webClient) {
        this.webClient = webClient;
    }



    @Override
    public Mono<AuthenticatedResponseBody> register(UserRegisterRequest r,
                                           String clientAddress) {
        return webClient
                .post()
                .uri(UserService.register)
                .bodyValue(r)
                .retrieve()
                .bodyToMono(UserLoginResponseBody.class)
                .flatMap(a -> webClient.post()
                        .uri(SessionService.createAccessSession)
                        .bodyValue(new UserSessionCreateRequest(
                                a.getUserId(),
                                clientAddress,
                                a.getUserAuthorities()
                        )).retrieve()
                        .bodyToMono(AuthenticatedResponseBody.class)
                )
                .onErrorMap(Conflict.class, e -> new Conflict("Username already exists."));
    }
}
