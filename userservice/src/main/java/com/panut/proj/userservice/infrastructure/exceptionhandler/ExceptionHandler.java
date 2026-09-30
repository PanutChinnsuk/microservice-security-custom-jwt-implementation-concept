package com.panut.proj.userservice.infrastructure.exceptionhandler;

import com.panut.micro.exceptionhandler.exception.handler.MonoGlobalExceptionHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExceptionHandler {
    @Bean
    public MonoGlobalExceptionHandler monoGlobalExceptionHandler() {
        return new MonoGlobalExceptionHandler();
    }
}
