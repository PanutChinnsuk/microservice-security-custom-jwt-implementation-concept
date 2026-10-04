package com.panut.micro.sessionservice.api.controller;

import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.servicemaps.paths.SessionService;
import com.panut.micro.sessionservice.api.request.UserSessionCreateRequest;
import com.panut.micro.sessionservice.api.request.UserSessionValidateRequest;
import com.panut.micro.sessionservice.api.response.SessionCreateResponse;
import com.panut.micro.sessionservice.api.response.SessionValidatedResponse;
import com.panut.micro.sessionservice.application.backend.service.UserSessionCreateService;
import com.panut.micro.sessionservice.application.backend.service.UserSessionValidationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(SessionService.prefixed)
public class SessionController {
    private final UserSessionCreateService userSessionCreateService;
    private final UserSessionValidationService userSessionValidationService;

    public SessionController(UserSessionCreateService userSessionCreateService,
                             UserSessionValidationService userSessionValidationService) {
        this.userSessionCreateService = userSessionCreateService;
        this.userSessionValidationService = userSessionValidationService;
    }

    @MonoServiceHasAuthority(SessionService.createAccessSessionAuhority)
    @PostMapping(SessionService.createAccessSessionMethod)
    public Mono<ResponseEntity<SessionCreateResponse>> createAccessSession(@RequestBody
                                                    @Valid UserSessionCreateRequest r) {
        return userSessionCreateService.createUserSession(
                r.getUserId(),r.getClientAddress()
        ).map(SessionCreateResponse::toResponse).map(ResponseEntity::ok);

    }

    @MonoServiceHasAuthority(SessionService.validateSessionAuhority)
    @PostMapping(SessionService.validateSessionMethod)
    public Mono<ResponseEntity<SessionValidatedResponse>> validateSession(@RequestBody
                                                                           @Valid UserSessionValidateRequest r) {
        return userSessionValidationService
                .validateUserSession(r.getSessionId(),
                        r.getCurrentUserId(),
                        r.getClientAddress())
                .map(ResponseEntity::ok);

    }
}
