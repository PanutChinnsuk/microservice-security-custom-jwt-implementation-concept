package com.panut.micro.encoderservice.controller;

import com.panut.micro.encoderservice.request.PasswordMatchingRequest;
import com.panut.micro.encoderservice.request.UserPasswordToHashRequest;
import com.panut.micro.encoderservice.service.EncoderService;
import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping(com.panut.micro.servicemaps.paths.EncoderService.prefixed)
public class EncoderServiceController {
    private final EncoderService encoderService;

    public EncoderServiceController(EncoderService encoderService) {
        this.encoderService = encoderService;
    }


    @MonoServiceHasAuthority(com.panut.micro.servicemaps.paths.EncoderService.hashAuthority)
    @PostMapping(com.panut.micro.servicemaps.paths.EncoderService.hashMethod)
    public Mono<String> hash(@RequestBody @Valid UserPasswordToHashRequest r) {
        log.info("Returned hashed.");
        return encoderService.toHash(r.getAny());
    }

    @MonoServiceHasAuthority(com.panut.micro.servicemaps.paths.EncoderService.matchAuthority)
    @PostMapping(com.panut.micro.servicemaps.paths.EncoderService.matchMethod)
    public Mono<Boolean> match(@RequestBody @Valid PasswordMatchingRequest r) {
        log.info("Returned match.");
        return encoderService.isMatched(r.getRawPassword(), r.getHashedPassword());
    }


}
