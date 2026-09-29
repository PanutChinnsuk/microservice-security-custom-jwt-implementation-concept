package com.panut.micro.encoderservice.controller;

import com.panut.micro.encoderservice.service.EncoderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/encode")
public class EncoderServiceController {
    private final EncoderService encoderService;

    public EncoderServiceController(EncoderService encoderService) {
        this.encoderService = encoderService;
    }


    @PostMapping("/hash/{any}")
    public Mono<String> hash(@PathVariable("any") String any) {
        return encoderService.toHash(any);
    }
}
