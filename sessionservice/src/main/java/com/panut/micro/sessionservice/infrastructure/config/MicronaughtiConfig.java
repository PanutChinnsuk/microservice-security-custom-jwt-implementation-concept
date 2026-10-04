package com.panut.micro.sessionservice.infrastructure.config;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MicronaughtiConfig {

    @Value("${micronaughti.secret-key}")
    private String secretKey;


    @Bean
    public DefaultServiceSignatureConfig defaultServiceSignatureConfig() {
        DefaultServiceSignatureConfig config = new DefaultServiceSignatureConfig();
        config.setServiceKey(secretKey);

        return config;
    }



}
