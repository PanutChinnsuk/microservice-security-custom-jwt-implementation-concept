package com.panut.proj.userservice.infrastructure.model;


import com.panut.micro.micronaughti.persistence.UUIDStringBaseEntity;
import com.panut.proj.userservice.api.responsebody.UserLoginResponseBody;
import com.panut.proj.userservice.api.responsebody.UserResponseBody;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.UUID;


@Table(name = "users")
@Getter
public class User extends UUIDStringBaseEntity {
    @NotBlank
    @Column("username")
    private String username;

    @NotBlank
    @Column("password_hash")
    private String passwordHash;


    protected User() {

    }

    @Builder
    public User(String username,
                String passwordHash) {
        this.username = username;
        this.passwordHash = passwordHash;
        setInsert();
    }

    public UserResponseBody toResponse() {
        return new UserResponseBody(getId(), username);
    }

    public UserLoginResponseBody toLoginResponse() {
        return new UserLoginResponseBody(getId(), username, passwordHash);
    }



}
