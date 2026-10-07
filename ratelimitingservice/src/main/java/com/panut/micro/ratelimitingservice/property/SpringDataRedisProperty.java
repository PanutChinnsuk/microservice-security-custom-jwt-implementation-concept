package com.panut.micro.ratelimitingservice.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.data.redis")
@Data
public class SpringDataRedisProperty {
    private boolean isCluster;
    private String host;
    private int port;


    public String getHostAndPort() {
        return host + ":" + port;
    }
}
