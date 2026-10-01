package com.panut.micro.exceptionhandler.services.signature;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class ServiceJwtSignature {




    @Scheduled(fixedDelay = 1000)
    public void ass() {
        System.out.println("thisClass");
    }
}
