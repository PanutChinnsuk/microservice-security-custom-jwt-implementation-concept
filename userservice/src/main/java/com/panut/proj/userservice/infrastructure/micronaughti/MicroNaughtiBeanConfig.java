package com.panut.proj.userservice.infrastructure.micronaughti;

import com.panut.micro.micronaughti.exception.handler.MonoGlobalExceptionHandler;
import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.signature.ServiceJwtSignature;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class MicroNaughtiBeanConfig {



    @Bean
    public DefaultServiceSignatureConfig defaultServiceSignatureConfig() {
        DefaultServiceSignatureConfig serviceSignatureConfig = new DefaultServiceSignatureConfig();
        serviceSignatureConfig.setServiceKey("seserviceKeyserviceKeyserviceKeyserviceKeyserviceKeyserviceKeyserviceKeyrviceKey");
        serviceSignatureConfig.setRenewMinutes(15);

        return serviceSignatureConfig;
    }

    @Bean
    public ServiceJwtSignature serviceJwtSignature() {
        return new ServiceJwtSignature(defaultServiceSignatureConfig());
    }


    @Bean
    public SignatureWebClient signatureWebClient(WebClient.Builder builder) {
        return new SignatureWebClient(builder,
                serviceJwtSignature());
    }


}
