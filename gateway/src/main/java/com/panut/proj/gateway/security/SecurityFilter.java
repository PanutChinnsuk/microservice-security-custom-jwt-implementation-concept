package com.panut.proj.gateway.security;

import com.panut.micro.micronaughti.exception.BusinessException;
import com.panut.micro.micronaughti.exception.RateLimitExceeded;
import com.panut.micro.micronaughti.services.ServerHttpRequests;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenClaim;
import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenHeader;
import com.panut.micro.micronaughti.services.signature.jwt.info.UserTokenInfo;
import com.panut.micro.servicemaps.paths.RateLimitingService;
import com.panut.micro.servicemaps.paths.SessionService;
import com.panut.proj.gateway.request.ApiRateLimitRequest;
import com.panut.proj.gateway.request.UserSessionValidateRequest;
import com.panut.proj.gateway.response.SessionValidatedResponse;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class SecurityFilter implements GlobalFilter, Ordered {
    private final WebClient webClient;

    public SecurityFilter(WebClient webClient) {
        this.webClient = webClient;
    }

    private Mono<UserTokenInfo> rateLimiting(UserTokenInfo info) {
        return webClient.post()
                .uri(RateLimitingService.api)
                .bodyValue(new ApiRateLimitRequest(info.sessionId()))
                .retrieve()
                .bodyToMono(Boolean.class)
                .filter(Boolean::booleanValue)
                .switchIfEmpty(Mono.error(() -> new RateLimitExceeded("Rate limit exceeded")))
                .thenReturn(info);
    }

    private Mono<SessionValidatedResponse> validateUserSession(UserTokenInfo info,
                                                               ServerWebExchange ex) {
        return webClient.post()
                .uri(SessionService.validateSession)
                .bodyValue(new UserSessionValidateRequest(info.userId(),
                        info.sessionId(), ServerHttpRequests
                        .getIpAddress(ex.getRequest())))
                .retrieve()
                .bodyToMono(SessionValidatedResponse.class)
                .onErrorMap(BusinessException.class,
                        e -> new BusinessException("Invalid user session."));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("Before rate limiting.");
        if (1==1) {
            System.out.println("Before rate limiting.");

            return Mono.just(new UserTokenInfo("sessionId", "userId"))
                    .flatMap(a -> rateLimiting(a))
                    //.flatMap(a -> validateUserSession(a, exchange))
                    .then(chain.filter(exchange));
        }



        return JwtTokenHeader.hasHeader(JwtTokenHeader.USER_AUTH_HEADER, exchange)
                .flatMap(has -> {
                    if (!has) return chain.filter(exchange);
                    return JwtTokenHeader.getUserToken(exchange)
                            .flatMap(JwtTokenClaim::getValidatedUser)
                            .flatMap(JwtTokenClaim::getTokenId)
                            .flatMap(a -> rateLimiting(a))
                            .flatMap(a -> validateUserSession(a, exchange))
                            .then(chain.filter(exchange));
                });

    }

    @Override
    public int getOrder() {
        return -1000;
    }
}
