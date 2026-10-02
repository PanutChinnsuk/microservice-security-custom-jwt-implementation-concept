package com.panut.micro.encoderservice.config;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.filters.ServiceAuthorityMonoSignatureFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MicronaughtiConfig {
    @Bean
    public DefaultServiceSignatureConfig defaultServiceSignatureConfig() {
        DefaultServiceSignatureConfig serviceSignatureConfig = new DefaultServiceSignatureConfig();
        serviceSignatureConfig.setServiceKey("seserviceKeyserviceKeyserviceKeyserviceKeyserviceKeyserviceKeyserviceKeyrviceKey");
        serviceSignatureConfig.setRenewMinutes(15);

        return serviceSignatureConfig;
    }


}
