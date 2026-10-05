package com.panut.micro.micronaughti.services.signature.jwt;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public class JwtTokenHeader {
    public static final String SERVICE_AUTH_HEADER = "ServiceAuthorization";
    public static final String USER_AUTH_HEADER = "Authorization";



    private static final Mono<String> getFromHeader(String header,
                                       ServerWebExchange serverWebExchange) {
        return Mono.justOrEmpty(serverWebExchange.getRequest()
                .getHeaders()
                .getFirst(SERVICE_AUTH_HEADER));
    }

    public static final Mono<String> getServiceToken(ServerWebExchange serverWebExchange) {
        return Mono.defer(() -> {
                    return getFromHeader(SERVICE_AUTH_HEADER, serverWebExchange);
                }
        );
    }

    public static final Mono<String> getUserToken(ServerWebExchange serverWebExchange) {
        return Mono.defer(() -> {
                    return getFromHeader(USER_AUTH_HEADER, serverWebExchange);
                }
        );
    }


}
