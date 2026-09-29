package com.panut.proj.userservice.infrastructure.model;


import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Properties;
import java.util.UUID;

@Table(name = "user_roles")
@Getter
public class UserRole {
    @Id
    @Column("user_role_id")
    private UUID userRoleId = UUID.randomUUID();

    @Column("user_id")
    private UUID userId;

    @Column("user_role_type_id")
    private Long userRoleTypeId;

    protected UserRole() {

    }


    @Builder
    public UserRole(UUID userId,
                    Long userRoleTypeId) {
        this.userId = userId;
        this.userRoleTypeId = userRoleTypeId;
    }
}
