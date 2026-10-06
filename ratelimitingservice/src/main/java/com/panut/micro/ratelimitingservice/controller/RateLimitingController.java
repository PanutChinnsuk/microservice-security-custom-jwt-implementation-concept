package com.panut.micro.ratelimitingservice.controller;

import com.panut.micro.micronaughti.services.aop.anno.MonoServiceHasAuthority;
import com.panut.micro.ratelimitingservice.request.ApiRateLimitRequest;
import com.panut.micro.ratelimitingservice.service.RateLimitService;
import com.panut.micro.servicemaps.paths.RateLimitingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(RateLimitingService.prefixed)
public class RateLimitingController {
    private final RateLimitService rateLimitService;

    public RateLimitingController(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }


    @MonoServiceHasAuthority(RateLimitingService.apiAuthority)
    @PostMapping(RateLimitingService.apiMethod)
    public Mono<Boolean> api(@RequestBody @Valid ApiRateLimitRequest r) {
        return rateLimitService.fallback(r.getSessionId());
    }

}
