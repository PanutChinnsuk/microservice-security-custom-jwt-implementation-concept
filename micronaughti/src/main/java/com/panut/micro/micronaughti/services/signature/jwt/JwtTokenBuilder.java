package com.panut.micro.micronaughti.services.signature.jwt;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

@Slf4j
public class JwtTokenBuilder {
    private static final long preRenew = 1L;


    public static String build(DefaultServiceSignatureConfig config) {
        List<String> serviceAuthorities = config.getServiceAuthorities();
        log.info("Service authorities list size: " + serviceAuthorities.size());

        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(Date.from(Instant.now().plus(
                        config.getRenewMinutes() + preRenew, ChronoUnit.MINUTES
                )))
                .claim(JwtTokenClaim.SERVICE_AUTHORITY_CLAIM, serviceAuthorities)
                .signWith(config.getServiceKey())
                .compact();
    }
}
