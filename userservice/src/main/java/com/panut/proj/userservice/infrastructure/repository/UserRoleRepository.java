package com.panut.proj.userservice.infrastructure.repository;

import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRole;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;


public interface UserRoleRepository extends ReactiveCrudRepository<UserRole,
        String> {



    @Query("""
            SELECT 1 FROM user_roles ur
            INNER JOIN user_role_types urt
            ON urt.user_role_enum = :userRoleEnum
            AND urt.user_role_type_id = ur.user_role_type_id
            WHERE ur.user_id = :userId
            """)
    Mono<UserRole> alreadyExists(@Param("userRoleEnum")UserRoleEnum addingUserRoleEnum,
                                 @Param("userId") String userId);

    Mono<Void> deleteByUserId(String userId);
    Mono<UserRole> findByUserId(String userId);



    @Query("""
            SELECT urt.user_role_enum FROM user_roles ur
            INNER JOIN user_role_types urt
            ON urt.user_role_type_id = ur.user_role_type_id
            WHERE ur.user_id = :userId
            """)
    Flux<String> findAllUserRoles(@Param("userId") String userId);
}
