package com.panut.proj.gateway.config;

import com.netflix.appinfo.InstanceInfo;
import com.netflix.discovery.EurekaClient;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URI;
import java.util.List;

@Configuration
public class RouteConfig {



    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/use/**")
                        .uri("lb://USECASESERVICE"))
                .route(r -> r.path("/user/**")
                        .uri("lb://USERSERVICE"))
                .route(r -> r.path("/authentication/**")
                        .uri("lb://AUTHENTICATIONSERVICE"))



                .build();
    }



}
