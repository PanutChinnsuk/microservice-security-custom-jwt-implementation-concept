package com.panut.micro.exceptionhandler.services.config;

import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;


public class ServiceSignatureConfig {
    private String serviceKey;


    public SecretKey getServiceKey() {
        if (serviceKey == null || serviceKey.isBlank()) {
            throw new IllegalStateException("Set handshaked service key before applying service" +
                    " authority.");
        }

        return Keys.hmacShaKeyFor(serviceKey.getBytes(StandardCharsets.UTF_8));
    }

    public void setServiceKey(String serviceKey) {
        this.serviceKey = serviceKey;
    }
}
