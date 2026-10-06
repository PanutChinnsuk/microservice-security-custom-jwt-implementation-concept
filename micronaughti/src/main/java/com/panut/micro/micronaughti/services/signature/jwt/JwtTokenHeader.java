package com.panut.micro.micronaughti.services.signature.jwt;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

public class JwtTokenHeader {
    public static final String SERVICE_AUTH_HEADER = "ServiceAuthorization";
    public static final String USER_AUTH_HEADER = "Authorization";



    private static final Mono<String> getFromHeader(String header,
                                       ServerWebExchange serverWebExchange) {
        return Mono.fromCallable(() -> serverWebExchange.getRequest()
                .getHeaders()
                .getFirst(header))
                .subscribeOn(Schedulers.boundedElastic());
    }

    public static final Mono<String> getServiceToken(ServerWebExchange serverWebExchange) {
         return getFromHeader(SERVICE_AUTH_HEADER, serverWebExchange);


    }

    public static final Mono<String> getUserToken(ServerWebExchange serverWebExchange) {
        return getFromHeader(USER_AUTH_HEADER, serverWebExchange);

    }

    public static final Mono<Boolean> hasHeader(String header,
                                          ServerWebExchange serverWebExchange) {
        return Mono.fromCallable(() -> serverWebExchange
                .getRequest().getHeaders()
                .containsHeader(header))
                .subscribeOn(Schedulers.boundedElastic());

    }


}
