package com.panut.proj.userservice.api.controller.client;

import com.panut.proj.userservice.api.request.UserAddRequest;
import com.panut.proj.userservice.api.request.UserRoleAddRequest;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import com.panut.proj.userservice.application.backend.user.UserOrchestrator;
import com.panut.proj.userservice.application.backend.user.service.UserCreateService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user/admin")
public class UserAdminController {
    private final UserOrchestrator userOrchestrator;

    public UserAdminController(UserOrchestrator userOrchestrator) {
        this.userOrchestrator = userOrchestrator;
    }


    @PostMapping("/add")
    public Mono<ResponseEntity<UserResponseBody>> addUser(@Valid
                                                          @RequestBody
                                                          UserAddRequest r) {
        return userOrchestrator
                .createUser(r.getUsername(),
                        r.getUserPassword())
                .map(ResponseEntity::ok);
    }
}
