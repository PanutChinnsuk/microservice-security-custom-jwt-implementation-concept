package com.panut.proj.userservice.infrastructure.repository;

import com.panut.proj.userservice.infrastructure.model.User;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;


public interface UserRepository extends ReactiveCrudRepository<User,
        String> {

    Mono<User> findByUsername(String username);
}
