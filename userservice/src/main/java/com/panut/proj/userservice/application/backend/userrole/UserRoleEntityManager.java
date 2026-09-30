package com.panut.proj.userservice.application.backend.userrole;

import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRole;
import com.panut.proj.userservice.infrastructure.repository.UserRoleRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserRoleEntityManager {
    private final UserRoleRepository userRoleRepository;

    public UserRoleEntityManager(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }



    public Mono<UserRole> save(final UserRole userRole) {
        return userRoleRepository.save(userRole);
    }
}

