package com.panut.micro.encoderservice.config;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.filters.ServiceAuthorityMonoSignatureFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MicronaughtiConfig {
    @Value("${micronaughti.secret-key}")
    private String secretKey;



    @Bean
    public DefaultServiceSignatureConfig defaultServiceSignatureConfig() {
        DefaultServiceSignatureConfig serviceSignatureConfig = new DefaultServiceSignatureConfig();
        serviceSignatureConfig.setServiceKey(secretKey);

        return serviceSignatureConfig;
    }





}
