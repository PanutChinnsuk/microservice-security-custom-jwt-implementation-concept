package com.panut.proj.userservice.application.backend.userroletype;

import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import com.panut.proj.userservice.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserRoleTypeEntityManager {
    private final UserRoleTypeRepository userRoleTypeRepository;

    public UserRoleTypeEntityManager(UserRoleTypeRepository userRoleTypeRepository) {
        this.userRoleTypeRepository = userRoleTypeRepository;
    }



    public Mono<UserRoleType> save(final UserRoleType userRoleType) {
        return userRoleTypeRepository.save(userRoleType);
    }
}
