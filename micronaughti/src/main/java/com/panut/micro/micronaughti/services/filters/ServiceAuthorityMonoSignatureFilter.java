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

    private Mono<Void> putContext(ServerWebExchange exchange, WebFilterChain chain,
                                  ServicePrincipal servicePrincipal) {
        return chain.filter(exchange)
                .contextWrite(c -> c.put(ServicePrincipal.class,
                        servicePrincipal));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        log.debug("Entered ServiceAuthorityMonoSignatureFilter.");

        return JwtTokenHeader
                .getServiceToken(exchange)
                .doOnNext(a -> log.debug("Get token from exchange."))
                .flatMap(a -> JwtTokenClaim.getValidatedService(a))
                .doOnNext(a -> log.debug("Turned token into claims."))
                .flatMap(a -> JwtTokenClaim.getServiceAuthority(a))
                .doOnNext(a -> log.debug("Get service authority from validated claims."))
                .flatMap(a -> ServicePrincipal.toNew(a))
                .doOnNext(a -> log.debug("Turned service authority into authority principal."))
                .switchIfEmpty(Mono.defer(() -> {
                    return Mono.just(ServicePrincipal.defaultWithAccess("NONE"));
                }))
                .doOnNext(a -> a.getAuthority().stream().forEach(s ->
                        log.debug("Service authorities -> {}", s)))
                .flatMap(a -> putContext(exchange, chain, a));
    }


    @Override
    public int getOrder() {
        return -300;
    }
}
