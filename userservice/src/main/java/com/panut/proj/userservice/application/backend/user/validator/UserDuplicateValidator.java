package com.panut.proj.userservice.application.backend.user.validator;

import com.panut.micro.micronaughti.exception.Conflict;
import com.panut.proj.userservice.infrastructure.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class UserDuplicateValidator {
    private final UserRepository userRepository;

    public UserDuplicateValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public Mono<Void> validateDuplicate(String username) {
        log.info("Duplicate username check: " + username);
        return userRepository.findByUsername(username)
                .flatMap(a -> Mono.error(() ->
                        new Conflict("Username is already exist.")))
                .then();

    }
}
