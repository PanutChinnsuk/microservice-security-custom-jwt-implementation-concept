package com.panut.micro.ratelimitingservice.impl;

import com.github.benmanes.caffeine.cache.Cache;
import com.panut.micro.ratelimitingservice.config.ratelimit.BucketConfig;
import com.panut.micro.ratelimitingservice.config.ratelimit.DistributedBucketConfig;
import com.panut.micro.ratelimitingservice.service.RateLimitService;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.distributed.AsyncBucketProxy;
import io.github.bucket4j.distributed.proxy.AsyncProxyManager;
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class RateLimitingServiceImpl implements RateLimitService {
    private final Cache<String, Bucket> bucketCache;
    private final AsyncProxyManager<String> proxyManager;

    public RateLimitingServiceImpl(Cache<String, Bucket> bucketCache,
                                   @Lazy
                                   AsyncProxyManager<String> proxyManager) {
        this.bucketCache = bucketCache;
        this.proxyManager = proxyManager;
    }

    public Mono<Boolean> fallback(String sessionId) {
        return Mono.fromCallable(() -> bucketCache.get(sessionId,
                        a -> BucketConfig.defaultBucket())
                .tryConsume(1))
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Override
    public Mono<Boolean> limit(String sessionId) {
       return Mono.defer(() -> {
              AsyncBucketProxy bucket = proxyManager
                      .getProxy(sessionId, () -> CompletableFuture
                              .completedFuture(DistributedBucketConfig
                                      .defaultConfiguration()));
              return Mono.fromFuture(bucket.tryConsume(1))
                      .doOnNext(a -> log.info("Successfully rate limit " +
                              "via distributed redis. {}", a));
       }).onErrorResume(e -> {
           log.error("Failed to rate limiting via distributed redis, " +
                   "fall back to in memory per service instance.");

           return fallback(sessionId);
       });

    }



}
