package com.panut.proj.userservice.application.backend.user.query;

import com.panut.micro.micronaughti.exception.NotFound;
import com.panut.proj.userservice.application.backend.userrole.query.UserRoleFinder;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserFinder {
    private final UserRepository userRepository;
    private final UserRoleFinder userRoleFinder;

    public UserFinder(UserRepository userRepository,
                      UserRoleFinder userRoleFinder) {
        this.userRepository = userRepository;
        this.userRoleFinder = userRoleFinder;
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

    public Mono<UserAuthorityQuery> findUserByUsernameWithAuthorities(String username) {
        return userRepository.findByUsername(username)
                .switchIfEmpty(Mono.<User>error(() ->
                        new NotFound("User not found by username for generic purpose.")))
                .flatMap(a -> {
                    return userRoleFinder.getAllUserRoles(a.getId())
                            .map(list -> new UserAuthorityQuery(a, list));

                });
    }
}
