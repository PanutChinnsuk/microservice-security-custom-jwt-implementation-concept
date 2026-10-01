package com.panut.micro.micronaughti.services.config;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


public class DefaultServiceSignatureConfig {
    private static String serviceKey;
    private static List<String> serviceAuthorities = new ArrayList<>();
    private static long renewMinutes = 15L;


    public static SecretKey getServiceKey() {
        if (serviceKey == null || serviceKey.isBlank()) {
            throw new IllegalStateException("Set handshaked service key before applying service" +
                    " authority.");
        }

        return Keys.hmacShaKeyFor(serviceKey.getBytes(StandardCharsets.UTF_8));
    }

    public void setServiceKey(String serviceKey) {
        this.serviceKey = serviceKey;
    }

    public void addAuthority(String authority) {
        serviceAuthorities.add(authority);
    }

    public void setRenewMinutes(int renewMinutes) {
        this.renewMinutes = renewMinutes;
    }



    public List<String> getServiceAuthorities() {
        return serviceAuthorities;
    }

    public long getRenewMinutes() {
        return renewMinutes;
    }


}
