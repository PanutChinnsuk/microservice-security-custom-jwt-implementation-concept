package com.panut.micro.micronaughti.services.filters;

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
            if (!c.hasKey(SecurityContext.class)) {
                log.info("User does not have security context in current chain.");
                return chain.filter(exchange);
            }
            log.info("User does have security context in current chain.");

            return JwtTokenHeader.getUserToken(exchange)
                    .doOnNext(a -> log.info("Get user token."))
                    .flatMap(JwtTokenClaim::getValidatedUser)
                    .doOnNext(a -> log.info("Get validated user token."))
                    .flatMap(JwtTokenClaim::toUserSignature)
                    .doOnNext(a -> log.info("To user signature."))
                    .map(a -> new UsernamePasswordAuthenticationToken(a, null,
                            a.getAuthorities()))
                    .flatMap(a -> chain.filter(exchange)
                            .contextWrite(ReactiveSecurityContextHolder.withAuthentication(a)));
        });

    }


    @Override
    public int getOrder() {
        return -299;
    }
}
