package com.panut.micro.sessionservice.config;

import com.panut.micro.sessionservice.IntegrationDevTest;
import com.panut.micro.sessionservice.application.config.SessionConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class SessionConfigTest implements IntegrationDevTest {
    @Autowired
    private SessionConfig sessionConfig;


    @Test
    public void shouldConfigApply() {
        Assertions.assertTrue(sessionConfig.getAccessExpiresMinutes() > 0);
        Assertions.assertNotNull(sessionConfig.getExpiryBasedTimeZone());
    }
}
