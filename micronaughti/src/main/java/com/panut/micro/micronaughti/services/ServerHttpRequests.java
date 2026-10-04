package com.panut.micro.micronaughti.services;

import org.springframework.http.server.reactive.ServerHttpRequest;

public class ServerHttpRequests {



    public static final String getIpAddress(ServerHttpRequest request) {
        return request.getRemoteAddress()
                .getAddress()
                .getHostAddress();
    }
}
