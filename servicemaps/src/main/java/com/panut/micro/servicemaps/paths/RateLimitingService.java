package com.panut.micro.servicemaps.paths;


import com.panut.micro.servicemaps.ServiceIds;

public class RateLimitingService {
    private static final String MY_ID = ServiceIds.RATELIMITINGSERVICE;
    public static final String prefixed = "/ratelimit";

    public static final String apiMethod = "/api";
    public static final String apiAuthority = "ratelimiting.api";
    public static final String api = "lb://" + MY_ID + prefixed + apiMethod;





}
