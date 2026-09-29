package com.panut.proj.userservice.api.controller;

import com.panut.proj.userservice.api.request.UserRoleTypeCreateRequest;
import com.panut.proj.userservice.api.responsebody.UserRoleTypeResponseBody;
import com.panut.proj.userservice.application.backend.userroletype.UserRoleTypeOrchestrator;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user/user-role-type")
public class UserRoleTypeController {
    private final UserRoleTypeOrchestrator userRoleTypeOrchestrator;

    public UserRoleTypeController(UserRoleTypeOrchestrator userRoleTypeOrchestrator) {
        this.userRoleTypeOrchestrator = userRoleTypeOrchestrator;
    }


    @PostMapping("/insert-enum")
    public Mono<ResponseEntity<UserRoleTypeResponseBody>> insertEnum(
            @Valid @RequestBody UserRoleTypeCreateRequest r) {
        return userRoleTypeOrchestrator
                .insertUserRoleEnum(r.getUserRoleEnum())
                .map(ResponseEntity::ok);
    }
}
