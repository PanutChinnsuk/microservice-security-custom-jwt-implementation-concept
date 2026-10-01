package com.panut.micro.micronaughti.services.signature.jwt;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import reactor.core.publisher.Mono;

import java.util.List;

public class JwtTokenClaim {


    public static Mono<Claims> getValidated(String token) {
        return Mono.fromSupplier(() -> {
            try {
                return Jwts.parser()
                        .verifyWith(DefaultServiceSignatureConfig.getServiceKey())
                        .build()
                        .parseSignedClaims(token)
                        .getPayload();
            }catch (Exception e) {
                return null;
            }



        });
    }

    public static Mono<List<String>> getServiceAuthority(Claims claims) {
        return Mono.justOrEmpty(claims.get(JwtTokenHeader.SERVICE_AUTH_HEADER, List.class));
    }




}
