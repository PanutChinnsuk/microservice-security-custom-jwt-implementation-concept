package com.panut.micro.encoderservice.service;

import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.publisher.MonoSink;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

@Service
public class EncoderService {
    private final PasswordEncoder passwordEncoder;

    public EncoderService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }



    public Mono<String> toHash(final String any) {
        return Mono.fromCallable(() -> passwordEncoder.encode(any))
                .subscribeOn(Schedulers.boundedElastic());
    }


    public Mono<Boolean> isMatched(final String raw,
                                   final String hashed) {
        return Mono.fromCallable(() -> passwordEncoder.matches(raw, hashed))
                .subscribeOn(Schedulers.boundedElastic());
    }
}
