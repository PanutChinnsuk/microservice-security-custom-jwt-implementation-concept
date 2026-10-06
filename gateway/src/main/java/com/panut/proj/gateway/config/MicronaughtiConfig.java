package com.panut.proj.gateway.config;

import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.signature.ServiceJwtSignature;
import com.panut.micro.servicemaps.paths.PieceOfShit;
import com.panut.micro.servicemaps.paths.RateLimitingService;
import com.panut.micro.servicemaps.paths.SessionService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class MicronaughtiConfig {

    @Value("${micronaughti.secret-key}")
    private String secretKey;

    @Bean
    public DefaultServiceSignatureConfig defaultServiceSignatureConfig() {
        DefaultServiceSignatureConfig config = new DefaultServiceSignatureConfig();
        config.setServiceKey(secretKey);
        config.addAuthority(SessionService.validateSessionAuhority);
        config.addAuthority(RateLimitingService.apiAuthority);



        return config;
    }


    @Bean
    public ServiceJwtSignature serviceJwtSignature() {
        return new ServiceJwtSignature(defaultServiceSignatureConfig());
    }


    @Bean
    public SignatureWebClient signatureWebClient(WebClient.Builder builder) {
        return new SignatureWebClient(builder, serviceJwtSignature());
    }
}
