package com.panut.proj.userservice.api.controller.internal;

import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.servicemaps.paths.UserService;
import com.panut.proj.userservice.api.request.UserRegisterRequest;
import com.panut.proj.userservice.api.responsebody.UserLoginResponseBody;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.application.backend.user.service.UserInternalQueryService;
import com.panut.proj.userservice.application.orchestrator.UserOrchestrator;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(UserService.prefixed)
public class UserInternalController {
    private final UserOrchestrator userOrchestrator;
    private final UserInternalQueryService userInternalQueryService;

    public UserInternalController(UserInternalQueryService userInternalQueryService,
                                  UserOrchestrator userOrchestrator) {
        this.userInternalQueryService = userInternalQueryService;
        this.userOrchestrator = userOrchestrator;
    }

    @MonoServiceHasAuthority(UserService.getForLoginAuthority)
    @GetMapping(UserService.getForLoginMethod)
    public Mono<UserLoginResponseBody> getForLogin(@PathVariable("username") String username) {
        return userInternalQueryService.getForLogin(username);
    }

    @MonoServiceHasAuthority(UserService.getByUsernameAuthority)
    @GetMapping(UserService.getByUsernameMethod)
    public Mono<UserResponseBody> getByUsername(@PathVariable("username") String username) {
        return userInternalQueryService.findByUsername(username);
    }

    @MonoServiceHasAuthority(UserService.getByUserIdAuthority)
    @GetMapping(UserService.getByUserIdMethod)
    public Mono<UserResponseBody> getByUserId(@PathVariable("userId") String userId) {
        return userInternalQueryService.findByUserId(userId);
    }

    @MonoServiceHasAuthority(UserService.registerAuthority)
    @PostMapping(UserService.registerMethod)
    public Mono<UserLoginResponseBody> register(@RequestBody @Valid
                                           UserRegisterRequest r) {
        return userOrchestrator.createUser(r.getUsername(),
                r.getUserPassword());
    }



}
