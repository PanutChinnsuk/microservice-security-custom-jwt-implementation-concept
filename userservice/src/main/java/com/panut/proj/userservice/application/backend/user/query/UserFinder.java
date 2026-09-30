package com.panut.proj.userservice.application.backend.user.query;

import com.panut.micro.exceptionhandler.exception.NotFound;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserFinder {
    private final UserRepository userRepository;

    public UserFinder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public Mono<User> findGenericUser(final String userId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.<User>error(() ->
                        new NotFound("User not found by id for generic purpose.")));
    }
}
