package com.panut.proj.userservice.application.backend.user;

import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserEntityManager {
    private final UserRepository userRepository;

    public UserEntityManager(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Mono<User> save(final User user) {
        return userRepository.save(user);
    }
}
