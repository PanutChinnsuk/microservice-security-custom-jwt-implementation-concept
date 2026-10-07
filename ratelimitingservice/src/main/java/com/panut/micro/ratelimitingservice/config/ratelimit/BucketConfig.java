package com.panut.micro.ratelimitingservice.config.ratelimit;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;

import java.time.Duration;


public class BucketConfig {
    public static Bandwidth defaultBandwidth() {
        return Bandwidth.builder()
                .capacity(10)
                .refillGreedy(1, Duration.ofSeconds(10))
                .build();
    }

    public static Bucket defaultBucket() {
        return Bucket.builder()
                .addLimit(defaultBandwidth())
                .build();
    }
}
