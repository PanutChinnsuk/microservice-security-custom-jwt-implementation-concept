package com.panut.micro.micronaughti.services.filters;

import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenClaim;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenHeader;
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
public class UserAuthorityFilter implements WebFilter, Ordered {


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        return Mono.deferContextual(c -> {
            if (c.hasKey(SecurityContext.class)) {
                return chain.filter(exchange);
            }


            return JwtTokenHeader.getUserToken(exchange)
                    .flatMap(JwtTokenClaim::getValidatedUser)
                    .flatMap(JwtTokenClaim::toUserSignature)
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
