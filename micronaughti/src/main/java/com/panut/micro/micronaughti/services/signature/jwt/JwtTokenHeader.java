package com.panut.micro.micronaughti.services.signature.jwt;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public class JwtTokenHeader {
    public static final String SERVICE_AUTH_HEADER = "ServiceAuthorization";



    public static final Mono<String> getToken(ServerWebExchange serverWebExchange) {
        return Mono.defer(() -> {
                    return Mono.justOrEmpty(serverWebExchange.getRequest()
                            .getHeaders()
                            .getFirst(SERVICE_AUTH_HEADER));
                }
        );
    }
}
