package com.panut.proj.userservice.api.controller.client;

import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.proj.userservice.api.request.UserRoleAddRequest;
import com.panut.proj.userservice.api.responsebody.UserRoleResponseBody;
import com.panut.proj.userservice.application.backend.userrole.UserRoleOrchestrator;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user/admin/user-role")
public class UserAdminRoleController {
    private final UserRoleOrchestrator userRoleOrchestrator;

    public UserAdminRoleController(UserRoleOrchestrator userRoleOrchestrator) {
        this.userRoleOrchestrator = userRoleOrchestrator;
    }


    @PostMapping("/add")
    public Mono<ResponseEntity<UserRoleResponseBody>> addUserRole(
            @Valid @RequestBody UserRoleAddRequest r) {


        return userRoleOrchestrator.addUserRole(r.getUserId(),
                r.getUserRoleEnum()).map(ResponseEntity::ok);
    }
}
