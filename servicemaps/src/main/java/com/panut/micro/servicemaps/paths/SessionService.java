package com.panut.micro.servicemaps.paths;


import com.panut.micro.servicemaps.ServiceIds;

public class SessionService {
    private static final String MY_ID = ServiceIds.SESSIONSERVICE;
    public static final String prefixed = "/session";

    public static final String createAccessSessionMethod = "/user/access/create";
    public static final String createAccessSessionAuhority = "userservice.createAccessSession";
    public static final String createAccessSession = "lb://" + MY_ID + prefixed + createAccessSessionMethod;


    public static final String validateSessionMethod = "/validate";
    public static final String validateSessionAuhority = "userservice.validate";
    public static final String validateSession = "lb://" + MY_ID + prefixed + validateSessionMethod;



}
