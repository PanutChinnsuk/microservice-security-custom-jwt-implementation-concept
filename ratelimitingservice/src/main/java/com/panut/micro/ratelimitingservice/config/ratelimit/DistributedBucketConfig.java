package com.panut.micro.ratelimitingservice.config.ratelimit;


import io.github.bucket4j.BucketConfiguration;
import org.springframework.context.annotation.Configuration;


public class DistributedBucketConfig {
    public static BucketConfiguration defaultConfiguration() {
        return BucketConfiguration.builder()
                .addLimit(BucketConfig.defaultBandwidth())
                .build();
    }
}
