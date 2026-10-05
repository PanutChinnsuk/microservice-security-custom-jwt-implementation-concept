package com.panut.micro.sessionservice.application.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
@ConfigurationProperties(prefix = "session")
@Data
public class SessionConfig {
    private int accessExpiresMinutes;
    private String expiryBasedTimeZone;


    public LocalDateTime getAccessExpiry() {
        return LocalDateTime.now().plus(accessExpiresMinutes, ChronoUnit.MINUTES);
    }

}
