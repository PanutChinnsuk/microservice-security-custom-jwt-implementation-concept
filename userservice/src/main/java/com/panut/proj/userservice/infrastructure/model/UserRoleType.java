package com.panut.proj.userservice.infrastructure.model;

import com.panut.proj.userservice.api.responsebody.UserRoleTypeResponseBody;
import com.panut.proj.userservice.core.UserRoleEnum;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import reactor.core.publisher.Mono;

@Table(name = "user_role_types")
@Getter
public class UserRoleType {
    @Id
    @Column("user_role_type_id")
    private Long userRoleTypeId;


    @NotNull
    @Column("user_role_enum")
    private UserRoleEnum userRoleEnum;


    protected UserRoleType() {

    }


    @Builder
    public UserRoleType(UserRoleEnum userRoleEnum) {
        this.userRoleEnum = userRoleEnum;
    }


    public UserRoleTypeResponseBody toResponse() {
        return new UserRoleTypeResponseBody(userRoleTypeId,
                userRoleEnum);
    }
}
