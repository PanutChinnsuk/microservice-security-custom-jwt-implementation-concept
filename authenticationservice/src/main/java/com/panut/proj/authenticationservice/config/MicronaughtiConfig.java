package com.panut.proj.authenticationservice.config;

import com.panut.micro.micronaughti.services.client.SignatureWebClient;
import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.signature.ServiceJwtSignature;
import com.panut.micro.servicemaps.paths.EncoderService;
import com.panut.micro.servicemaps.paths.SessionService;
import com.panut.micro.servicemaps.paths.UserService;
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
        config.addAuthority(UserService.getForLoginAuthority);
        config.addAuthority(EncoderService.matchAuthority);
        config.addAuthority(SessionService.createAccessSessionAuhority);
        config.addAuthority(UserService.registerAuthority);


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
