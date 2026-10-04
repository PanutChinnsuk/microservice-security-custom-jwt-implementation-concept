package com.panut.proj.userservice.infrastructure.micronaughti;

import com.panut.micro.micronaughti.exception.handler.MonoGlobalExceptionHandler;
import com.panut.micro.micronaughti.services.aop.MonoServiceHasAuthorityAspect;
import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.filters.ServiceAuthorityMonoSignatureFilter;
import com.panut.micro.micronaughti.services.signature.ServiceJwtSignature;
import com.panut.micro.servicemaps.paths.EncoderService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class MicroNaughtiBeanConfig {
    @Value("${micronaughti.secret-key}")
    private String secretKey;



    @Bean
    public DefaultServiceSignatureConfig defaultServiceSignatureConfig() {
        DefaultServiceSignatureConfig serviceSignatureConfig = new DefaultServiceSignatureConfig();

        serviceSignatureConfig.setServiceKey(secretKey);
        serviceSignatureConfig.addAuthority(EncoderService.hashAuthority);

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
