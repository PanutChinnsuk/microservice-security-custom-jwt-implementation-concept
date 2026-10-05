package com.panut.micro.micronaughti.services.config;

import io.jsonwebtoken.security.Keys;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@ConfigurationProperties(prefix = "session")
@Component
@Slf4j
public class SessionApiKey {
    private String secretKey;
    public static String SECRET_KEY;


    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
        SECRET_KEY = secretKey;
        log.info("Set SECRET_KEY static, SessionApikey");
    }

    public String getSecretKey() {
        return secretKey;
    }

    public static SecretKey get() {
        if (SECRET_KEY == null) throw new IllegalStateException("session.secret-key is not set.");


        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
}
