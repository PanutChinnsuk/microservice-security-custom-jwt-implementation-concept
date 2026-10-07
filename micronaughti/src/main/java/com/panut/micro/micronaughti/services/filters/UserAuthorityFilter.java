package com.panut.micro.micronaughti.services.filters;

import com.panut.micro.micronaughti.exception.Unauthorized;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenClaim;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenHeader;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class UserAuthorityFilter implements WebFilter, Ordered {



    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        return Mono.deferContextual(c -> {
            if (c.hasKey(SecurityContext.class)) {
                log.info("User already have security context in current chain.");
                return chain.filter(exchange);
            }
            log.info("User auto set security context in current chain.");


            return JwtTokenHeader
                    .hasHeader(JwtTokenHeader.USER_AUTH_HEADER, exchange)
                            .flatMap(has -> {
                                if (!has) {
                                    log.info("User does have user auth header.");
                                    return chain.filter(exchange);
                                }
                                log.info("User has user auth header. authorizing token.");

                                return JwtTokenHeader.getUserToken(exchange)
                                        .doOnNext(a -> log.info("Get user token."))
                                        .switchIfEmpty(Mono.just("emptyToken"))
                                        .flatMap(JwtTokenClaim::getValidatedUser)
                                        .doOnNext(a -> log.info("Get validated user token."))
                                        .flatMap(JwtTokenClaim::toUserSignature)
                                        .doOnNext(a -> log.info("To user signature."))
                                        .map(a -> new UsernamePasswordAuthenticationToken(a, null,
                                                a.getAuthorities()))
                                        .flatMap(a -> chain.filter(exchange)
                                                .contextWrite(ReactiveSecurityContextHolder.withAuthentication(a)));
                            })
                    .onErrorMap(e -> new Unauthorized("Unauthorized user."));


        });

    }


    @Override
    public int getOrder() {
        return -299;
    }
}
