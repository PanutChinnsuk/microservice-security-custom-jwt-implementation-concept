package com.panut.micro.servicemaps.paths;


import com.panut.micro.servicemaps.ServiceIds;

public class UserService {
    private static final String MY_ID = ServiceIds.USERSERVICE;
    public static final String prefixed = "/user/internal";

    public static final String getByUsernameAuthority = "userservice.get-username";
    public static final String getByUsernameMethod = "/get-username/{username}";
    public static final String getByUsername = "lb://" + MY_ID + prefixed + getByUsernameMethod;

    public static final String getByUserIdAuthority = "userservice.get-user-id";
    public static final String getByUserIdMethod = "/get-user-id/{userId}";
    public static final String getByUserId = "lb://" + MY_ID + prefixed + getByUserIdMethod;



}
