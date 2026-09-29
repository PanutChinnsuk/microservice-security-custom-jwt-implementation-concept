package com.panut.proj.userservice.api.responsebody;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.panut.proj.userservice.core.UserRoleEnum;
import com.panut.proj.userservice.infrastructure.model.UserRoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRoleTypeResponseBody {
    private Long userRoleTypeId;
    private UserRoleEnum userRoleEnum;



    @JsonIgnore
    public UserRoleTypeResponseBody map(UserRoleType userRoleType) {


        return new UserRoleTypeResponseBody(userRoleType.getUserRoleTypeId(),
                userRoleType.getUserRoleEnum());
    }
}
