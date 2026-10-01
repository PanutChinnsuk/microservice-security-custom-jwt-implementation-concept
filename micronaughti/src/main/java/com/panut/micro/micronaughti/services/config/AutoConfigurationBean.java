package com.panut.micro.micronaughti.services.config;

import com.panut.micro.micronaughti.exception.handler.MonoGlobalExceptionHandler;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@AutoConfiguration
public class AutoConfigurationBean {


    @Bean
    public MonoGlobalExceptionHandler monoGlobalExceptionHandler() {
        return new MonoGlobalExceptionHandler();
    }
}
