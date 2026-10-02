package com.panut.micro.micronaughti.services.signature.jwt;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
public class JwtTokenClaim {


    public static Mono<Claims> getValidated(String token) {
        return Mono.fromSupplier(() -> {
            try {
                Claims claims = Jwts.parser()
                        .verifyWith(DefaultServiceSignatureConfig.getServiceKey())
                        .build()
                        .parseSignedClaims(token)
                        .getPayload();


                log.debug("Successfully turned service authority token into validated claims.");
                return claims;
            }catch (Exception e) {
                log.error("Failed to get validated claims from service authority token. "
                        + e.getLocalizedMessage());
                return null;
            }



        });
    }

    public static Mono<List<String>> getServiceAuthority(Claims claims) {
        return Mono.fromSupplier(() -> {
            List<String> list =  claims.get(JwtTokenHeader.SERVICE_AUTH_HEADER, List.class);

            if (list == null || list.isEmpty()) {
                throw new IllegalStateException("Service Authority List is null or empty.");
            }

            return list;
        });
    }




}
