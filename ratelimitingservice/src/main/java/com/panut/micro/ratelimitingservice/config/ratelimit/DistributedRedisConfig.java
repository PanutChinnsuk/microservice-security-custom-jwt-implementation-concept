package com.panut.micro.ratelimitingservice.config.ratelimit;

import com.panut.micro.ratelimitingservice.property.SpringDataRedisClusterProperty;
import com.panut.micro.ratelimitingservice.property.SpringDataRedisProperty;
import io.github.bucket4j.distributed.ExpirationAfterWriteStrategy;
import io.github.bucket4j.distributed.proxy.AsyncProxyManager;
import io.github.bucket4j.redis.lettuce.Bucket4jLettuce;
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager;
import io.lettuce.core.*;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.cluster.ClusterClientOptions;
import io.lettuce.core.cluster.RedisClusterClient;
import io.lettuce.core.cluster.RedisClusterURIUtil;
import io.lettuce.core.cluster.api.StatefulRedisClusterConnection;
import io.lettuce.core.codec.ByteArrayCodec;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import org.springframework.boot.data.redis.autoconfigure.LettuceClientConfigurationBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import java.time.Duration;

@Configuration
public class DistributedRedisConfig {
    private final SpringDataRedisProperty springDataRedisProperty;
    private final SpringDataRedisClusterProperty springDataRedisClusterProperty;

    public DistributedRedisConfig(SpringDataRedisProperty springDataRedisProperty,
                                  SpringDataRedisClusterProperty springDataRedisClusterProperty) {
        this.springDataRedisProperty = springDataRedisProperty;
        this.springDataRedisClusterProperty = springDataRedisClusterProperty;
    }

    @Bean
    public LettuceClientConfigurationBuilderCustomizer customizer() {
        return a ->
                a.commandTimeout(Duration.ofSeconds(2))
                        .useSsl()
                        .build();
    }

    public RedisCodec<String,byte[]> defaultCodec() {
        return RedisCodec.of(
                StringCodec.UTF8,
                ByteArrayCodec.INSTANCE);
    }

    private TimeoutOptions defaultTimeoutOption() {
        return TimeoutOptions.builder()
                .fixedTimeout(Duration.ofSeconds(1))
                .build();
    }

    private SocketOptions defaultSocketOption() {
        return SocketOptions.builder()
                .connectTimeout(Duration.ofSeconds(1))
                .build();
    }

    private ClientOptions defaultClientOption() {
        return ClientOptions.builder()
                .timeoutOptions(defaultTimeoutOption())
                .socketOptions(defaultSocketOption())
                .build();
    }

    private ClusterClientOptions defaultClusterClientOption() {
        return ClusterClientOptions.builder()
                .timeoutOptions(defaultTimeoutOption())
                .socketOptions(defaultSocketOption())
                .build();
    }

    private StatefulRedisConnection<String, byte[]> standAlone() {
        RedisURI uri = RedisURI.create(springDataRedisProperty.getHost(),
                springDataRedisProperty.getPort());
        RedisClient client = RedisClient.create(uri);
        client.setOptions(defaultClientOption());

        return client.connect(defaultCodec());

    }

    private StatefulRedisClusterConnection<String, byte[]> cluster() {
        RedisClusterClient client = RedisClusterClient.create(springDataRedisClusterProperty
                .getUriNodes());
        client.setOptions(defaultClusterClientOption());

        return client.connect(defaultCodec());
    }

    private Bucket4jLettuce.LettuceBasedProxyManagerBuilder<String> fromStandalone() {
        return Bucket4jLettuce.casBasedBuilder(standAlone());
    }

    private Bucket4jLettuce.LettuceBasedProxyManagerBuilder<String> fromCluster() {
        return Bucket4jLettuce.casBasedBuilder(cluster());
    }

    @Bean
    @Lazy
    public AsyncProxyManager<String> lettuceBasedProxyManager() {
        Bucket4jLettuce.LettuceBasedProxyManagerBuilder<String> builder = springDataRedisProperty
                .isCluster()
                ? fromCluster()
                : fromStandalone();

        LettuceBasedProxyManager<String> manager =
                builder.expirationAfterWrite(
                                ExpirationAfterWriteStrategy.basedOnTimeForRefillingBucketUpToMax(
                                        Duration.ofSeconds(10)
                                )
                        ).build();


        return manager.asAsync();
    }
}
