package com.panut.proj.userservice.application.backend.user.query;

import com.panut.micro.micronaughti.exception.NotFound;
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


    public Mono<User> findGenericUserByUserId(final String userId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.<User>error(() ->
                        new NotFound("User not found by id for generic purpose.")));
    }


    public Mono<User> findGenericUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .switchIfEmpty(Mono.<User>error(() ->
                        new NotFound("User not found by username for generic purpose.")));
    }
}
