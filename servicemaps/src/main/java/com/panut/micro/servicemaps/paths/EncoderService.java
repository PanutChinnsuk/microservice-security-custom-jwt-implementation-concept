package com.panut.micro.servicemaps.paths;


import com.panut.micro.servicemaps.ServiceIds;

public class EncoderService {
    private static final String MY_ID = ServiceIds.ENCODERSERVICE;
    public static final String prefixed = "/encode";

    public static final String hashMethod = "/hash/{any}";
    public static final String hashAuthority = "encoder.hash";
    public static final String hash = "lb://" + MY_ID + prefixed + hashMethod;

    public static final String matchMethod = "/match/{raw}/{hash}";
    public static final String matchAuthority = "encoder.match";
    public static final String match = "lb://" + MY_ID + prefixed + matchMethod;



}
