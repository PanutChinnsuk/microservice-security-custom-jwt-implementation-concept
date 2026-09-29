package com.panut.proj.userservice.infrastructure.model;


import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;


@Table(name = "users")
@Getter
public class User {
    @Id
    @Column("user_id")
    private UUID userid = UUID.randomUUID();


    @NotBlank
    @Column("username")
    private String username;

    @NotBlank
    @Column("password_hash")
    private String password;


    protected User() {

    }

    @Builder
    public User(String username,
                String password) {
        this.username = username;
        this.password = password;
    }

}
