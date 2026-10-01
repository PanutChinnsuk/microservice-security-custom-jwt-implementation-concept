package com.panut.micro.micronaughti.services.signature;

import com.panut.micro.micronaughti.exception.Unauthorized;
import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenBuilder;
import com.panut.micro.micronaughti.services.signature.principal.ServicePrincipal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import reactor.core.publisher.Mono;

import java.util.concurrent.atomic.AtomicReference;


@Slf4j
public class ServiceJwtSignature {
    private final DefaultServiceSignatureConfig defaultServiceSignatureConfig;


    public ServiceJwtSignature(DefaultServiceSignatureConfig defaultServiceSignatureConfig) {
        this.defaultServiceSignatureConfig = defaultServiceSignatureConfig;
    }

    private AtomicReference<String> serviceSignature = new AtomicReference<>();


    @Scheduled(fixedDelayString = "#{1000 * (60 * @defaultServiceSignatureConfig.getRenewMinutes)}")
    public void setSignature() {

        String token;
        try {
            token = JwtTokenBuilder
                    .build(defaultServiceSignatureConfig);
        }catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        serviceSignature.set(token);
        log.info("Renew service signature.");
    }




    public String getServiceSignature() {
        String get = serviceSignature.get();
        if (get == null || get.isBlank()) {
            throw new IllegalStateException("Service signature has not yet been created.");
        }


        return get;
    }
}
