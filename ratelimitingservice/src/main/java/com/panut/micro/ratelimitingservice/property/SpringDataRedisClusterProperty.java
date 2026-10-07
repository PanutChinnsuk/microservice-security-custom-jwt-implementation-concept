package com.panut.micro.ratelimitingservice.property;

import io.lettuce.core.RedisURI;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "spring.data.redis.cluster")
@Data
public class SpringDataRedisClusterProperty {
    List<String> nodes;


    public List<RedisURI> getUriNodes() {
        return nodes.stream().map(RedisURI::create)
                .toList();
    }
}
