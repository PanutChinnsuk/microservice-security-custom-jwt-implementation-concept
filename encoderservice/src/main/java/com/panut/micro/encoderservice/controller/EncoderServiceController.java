package com.panut.micro.encoderservice.controller;

import com.panut.micro.encoderservice.service.EncoderService;
import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(com.panut.micro.servicemaps.paths.EncoderService.prefixed)
public class EncoderServiceController {
    private final EncoderService encoderService;

    public EncoderServiceController(EncoderService encoderService) {
        this.encoderService = encoderService;
    }


    @MonoServiceHasAuthority(com.panut.micro.servicemaps.paths.EncoderService.hashAuthority)
    @PostMapping(com.panut.micro.servicemaps.paths.EncoderService.hashMethod)
    public Mono<String> hash(@PathVariable("any") String any) {
        return encoderService.toHash(any);
    }
}
