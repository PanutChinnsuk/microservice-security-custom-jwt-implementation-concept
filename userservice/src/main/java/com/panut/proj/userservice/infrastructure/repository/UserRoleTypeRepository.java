package com.panut.proj.userservice.infrastructure.repository;

import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;


public interface UserRoleTypeRepository extends ReactiveCrudRepository<UserRoleType,
        Long> {


    Mono<UserRoleType> findByUserRoleEnum(UserRoleEnum userRoleEnum);

    Mono<Boolean> existsByUserRoleEnum(UserRoleEnum userRoleEnum);
}
