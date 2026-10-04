package com.panut.micro.servicemaps.paths;


import com.panut.micro.servicemaps.ServiceIds;

public class UserService {
    private static final String MY_ID = ServiceIds.USERSERVICE;
    public static final String prefixed = "/user/internal";


    public static final String getForLoginAuthority = "userservice.get-for-login";
    public static final String getForLoginMethod = "/get-for-login/{username}";
    public static final String getForLogin = "lb://" + MY_ID + prefixed + getForLoginMethod;

    public static final String getByUsernameAuthority = "userservice.get-username";
    public static final String getByUsernameMethod = "/get-username/{username}";
    public static final String getByUsername = "lb://" + MY_ID + prefixed + getByUsernameMethod;

    public static final String getByUserIdAuthority = "userservice.get-user-id";
    public static final String getByUserIdMethod = "/get-user-id/{userId}";
    public static final String getByUserId = "lb://" + MY_ID + prefixed + getByUserIdMethod;


    public static final String registerAuthority = "userservice.register";
    public static final String registerMethod = "/register";
    public static final String register = "lb://" + MY_ID + prefixed + registerMethod;



}
