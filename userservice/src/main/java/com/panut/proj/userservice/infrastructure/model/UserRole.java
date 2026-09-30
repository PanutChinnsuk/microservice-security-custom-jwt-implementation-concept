package com.panut.proj.userservice.infrastructure.model;


import com.panut.micro.exceptionhandler.persistence.UUIDStringBaseEntity;
import com.panut.proj.userservice.api.responsebody.UserRoleResponseBody;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Properties;
import java.util.UUID;

@Table(name = "user_roles")
@Getter
public class UserRole extends UUIDStringBaseEntity {
    @Column("user_id")
    private String userId;

    @Column("user_role_type_id")
    private Long userRoleTypeId;

    protected UserRole() {

    }


    @Builder
    public UserRole(String userId,
                    Long userRoleTypeId) {
        this.userId = userId;
        this.userRoleTypeId = userRoleTypeId;
        setInsert();
    }



}
