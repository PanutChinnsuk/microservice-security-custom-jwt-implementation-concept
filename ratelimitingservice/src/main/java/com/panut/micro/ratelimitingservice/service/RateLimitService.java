package com.panut.micro.ratelimitingservice.service;

import reactor.core.publisher.Mono;

public interface RateLimitService {
    Mono<Boolean> fallback(String sessionId);
}
