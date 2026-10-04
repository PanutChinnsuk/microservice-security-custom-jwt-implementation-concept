package com.panut.proj.authenticationservice.service.impl;

import com.panut.micro.micronaughti.exception.InvalidCredential;
import com.panut.micro.micronaughti.exception.NotFound;
import com.panut.micro.servicemaps.paths.EncoderService;
import com.panut.micro.servicemaps.paths.SessionService;
import com.panut.micro.servicemaps.paths.UserService;
import com.panut.proj.authenticationservice.controller.request.UserSessionCreateRequest;
import com.panut.proj.authenticationservice.controller.response.AuthenticatedResponseBody;
import com.panut.proj.authenticationservice.controller.response.UserLoginResponseBody;
import com.panut.proj.authenticationservice.controller.response.UserResponseBody;
import com.panut.proj.authenticationservice.service.LoginService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.function.Supplier;

@Service
public class LoginServiceImpl implements LoginService {
    private final WebClient webClient;

    public LoginServiceImpl(WebClient webClient) {
        this.webClient = webClient;
    }


    private InvalidCredential error() {
        return new InvalidCredential("Invalid username or password.");
    }

    private Mono<AuthenticatedResponseBody> requestCreateAccessSession(
            UserLoginResponseBody a,
            String rawPassword,
            String clientAddress
    ) {
        return webClient
                .post()
                .uri(EncoderService.match, rawPassword, a.getPasswordHash())
                .retrieve()
                .bodyToMono(Boolean.class)
                .flatMap(passwordMatched -> {
                    if (passwordMatched) return webClient
                            .post()
                            .uri(SessionService.createAccessSession)
                            .bodyValue(new UserSessionCreateRequest(a.getUserId(),
                                    clientAddress))
                            .retrieve()
                            .bodyToMono(AuthenticatedResponseBody.class);


                    return Mono.empty();
                });
    }

    @Override
    public Mono<AuthenticatedResponseBody> login(String username,
                                                 String rawPassword,
                                                 String clientAddress) {
        return webClient.post()
                .uri(UserService.getByUsername, username)
                .retrieve()
                .bodyToMono(UserLoginResponseBody.class)
                .flatMap(a -> requestCreateAccessSession(a,
                        rawPassword, clientAddress)
                ).switchIfEmpty(Mono.error(() -> error()))
                .onErrorMap(NotFound.class, a -> error());

    }
}
