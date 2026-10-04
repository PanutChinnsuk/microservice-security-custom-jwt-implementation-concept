package com.panut.proj.authenticationservice.controller;

import com.panut.micro.micronaughti.services.ServerHttpRequests;
import com.panut.proj.authenticationservice.controller.request.UserLoginRequest;
import com.panut.proj.authenticationservice.controller.request.UserRegisterRequest;
import com.panut.proj.authenticationservice.controller.response.AuthenticatedResponseBody;
import com.panut.proj.authenticationservice.service.impl.LoginServiceImpl;
import com.panut.proj.authenticationservice.service.impl.RegisterServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/authentication")
public class LoginController {
    private final LoginServiceImpl loginService;
    private final RegisterServiceImpl registerService;


    public LoginController(LoginServiceImpl loginService, RegisterServiceImpl registerService) {
        this.loginService = loginService;
        this.registerService = registerService;
    }


    @PostMapping("/login")
    public Mono<ResponseEntity<AuthenticatedResponseBody>> login(@RequestBody @Valid
                                                                 UserLoginRequest r,
                                                                 ServerHttpRequest ex) {
        return loginService.login(r.getUsername(),r.getPassword(),
                        ServerHttpRequests.getIpAddress(ex))
                .map(ResponseEntity::ok);
    }


    @PostMapping("/register")
    public Mono<ResponseEntity<AuthenticatedResponseBody>> register(@RequestBody @Valid
                                                                        UserRegisterRequest r,
                                                                 ServerHttpRequest ex) {
        return registerService.register(r, ServerHttpRequests.getIpAddress(ex))
                .map(ResponseEntity::ok);
    }
}
