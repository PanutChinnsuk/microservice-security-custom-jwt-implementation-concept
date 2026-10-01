package com.panut.micro.micronaughti.services.filters;


import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenClaim;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenHeader;
import com.panut.micro.micronaughti.services.signature.principal.ServicePrincipal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;


@Slf4j
public class ServiceAuthorityMonoSignatureFilter implements WebFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        return JwtTokenHeader
                .getToken(exchange)
                .flatMap(a -> JwtTokenClaim.getValidated(a))
                .flatMap(a -> JwtTokenClaim.getServiceAuthority(a))
                .flatMap(a -> ServicePrincipal.toNew(a))
                .flatMap(a -> chain
                        .filter(exchange).contextWrite(
                                c -> c.put(a.getClass(), a)
                        ))
                .doOnNext(a -> log.info("Put service authority from read."))
                .switchIfEmpty(chain.filter(exchange)
                        .doOnNext(a -> log.info("Empty service authority header."))
                );


    }


    @Override
    public int getOrder() {
        return -300;
    }
}
