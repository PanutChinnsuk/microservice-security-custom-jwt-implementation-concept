package com.panut.micro.ratelimitingservice.impl;

import com.github.benmanes.caffeine.cache.Cache;
import com.panut.micro.ratelimitingservice.config.FallbackBucketConfig;
import com.panut.micro.ratelimitingservice.service.RateLimitService;
import io.github.bucket4j.Bucket;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class RateLimitingServiceImpl implements RateLimitService {
    private final Cache<String, Bucket> bucketCache;

    public RateLimitingServiceImpl(Cache<String, Bucket> bucketCache) {
        this.bucketCache = bucketCache;
    }


    @Override
    public Mono<Boolean> fallback(String sessionId) {
       return Mono.fromCallable(() -> {
           return bucketCache.get(sessionId,
                   a -> FallbackBucketConfig.defaultBucket())
                   .tryConsume(1);
       }).subscribeOn(Schedulers.boundedElastic());
    }
}
