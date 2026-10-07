package com.panut.proj.userservice.application.backend.userrole.query;

import com.panut.proj.userservice.infrastructure.repository.UserRoleRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class UserRoleFinder {
    private final UserRoleRepository userRoleRepository;

    public UserRoleFinder(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }



    public Mono<List<String>> getAllUserRoles(String userId) {
        return userRoleRepository
                .findAllUserRoles(userId)
                .collectList();
    }

}
