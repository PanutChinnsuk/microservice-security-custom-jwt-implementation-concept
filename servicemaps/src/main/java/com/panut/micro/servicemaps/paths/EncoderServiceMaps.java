package com.panut.micro.servicemaps.paths;


import com.panut.micro.servicemaps.ServiceIds;

public class EncoderServiceMaps {
    private static final String MY_ID = ServiceIds.ENCODERSERVICE;

    public static final String hash = "lb://" + MY_ID + "/encode/hash/{any}";
}
