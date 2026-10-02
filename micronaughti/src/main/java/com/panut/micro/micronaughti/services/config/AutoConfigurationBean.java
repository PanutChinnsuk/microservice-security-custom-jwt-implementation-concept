package com.panut.micro.micronaughti.services.config;

import com.panut.micro.micronaughti.exception.handler.MonoGlobalExceptionHandler;
import com.panut.micro.micronaughti.services.aop.MonoServiceHasAuthorityAspect;
import com.panut.micro.micronaughti.services.filters.ServiceAuthorityMonoSignatureFilter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@AutoConfiguration
public class AutoConfigurationBean {


    @Bean
    public MonoGlobalExceptionHandler monoGlobalExceptionHandler() {
        return new MonoGlobalExceptionHandler();
    }


    @Bean
    public ServiceAuthorityMonoSignatureFilter authorityMonoSignatureFilter() {
        return new ServiceAuthorityMonoSignatureFilter();
    }

    @Bean
    public MonoServiceHasAuthorityAspect monoServiceHasAuthorityAspect() {
        return new MonoServiceHasAuthorityAspect();
    }
}
