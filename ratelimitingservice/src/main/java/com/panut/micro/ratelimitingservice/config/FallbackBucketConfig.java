package com.panut.micro.ratelimitingservice.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.BandwidthBuilder;
import io.github.bucket4j.Bucket;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;


public class FallbackBucketConfig {
    private static Bandwidth bandwidth() {
        return Bandwidth.builder()
                .capacity(10)
                .refillGreedy(1, Duration.ofSeconds(10))
                .build();
    }

    public static Bucket defaultBucket() {
        return Bucket.builder()
                .addLimit(bandwidth())
                .build();
    }
}
