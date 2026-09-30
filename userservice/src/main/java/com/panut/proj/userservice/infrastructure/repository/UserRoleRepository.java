package com.panut.proj.userservice.infrastructure.repository;

import com.panut.proj.userservice.infrastructure.model.User;
import com.panut.proj.userservice.infrastructure.model.UserRole;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;


public interface UserRoleRepository extends ReactiveCrudRepository<UserRole,
        UUID> {
}
