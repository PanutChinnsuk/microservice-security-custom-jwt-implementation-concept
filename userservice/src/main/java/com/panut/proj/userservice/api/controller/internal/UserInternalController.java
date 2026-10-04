package com.panut.proj.userservice.api.controller.internal;

import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.servicemaps.paths.UserService;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.application.backend.user.service.UserInternalQueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(UserService.prefixed)
public class UserInternalController {

    private final UserInternalQueryService userInternalQueryService;

    public UserInternalController(UserInternalQueryService userInternalQueryService) {
        this.userInternalQueryService = userInternalQueryService;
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
}
