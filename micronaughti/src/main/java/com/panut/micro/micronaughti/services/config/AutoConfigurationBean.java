package com.panut.micro.micronaughti.services.config;

import com.panut.micro.micronaughti.exception.handler.MonoGlobalExceptionHandler;
import com.panut.micro.micronaughti.services.aop.MonoServiceHasAuthorityAspect;
import com.panut.micro.micronaughti.services.filters.ServiceAuthorityMonoSignatureFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@AutoConfiguration
@Slf4j
public class AutoConfigurationBean {
    @Bean
    public MonoGlobalExceptionHandler monoGlobalExceptionHandler() {
        log.info("Auto config MonoGlobalExceptionHandler bean.");
        return new MonoGlobalExceptionHandler();
    }


    @Bean
    public ServiceAuthorityMonoSignatureFilter authorityMonoSignatureFilter() {
        log.info("Auto config ServiceAuthorityMonoSignatureFilter bean.");
        return new ServiceAuthorityMonoSignatureFilter();
    }

    @Bean
    public MonoServiceHasAuthorityAspect monoServiceHasAuthorityAspect() {
        log.info("Auto config MonoServiceHasAuthorityAspect bean.");
        return new MonoServiceHasAuthorityAspect();
    }
}
