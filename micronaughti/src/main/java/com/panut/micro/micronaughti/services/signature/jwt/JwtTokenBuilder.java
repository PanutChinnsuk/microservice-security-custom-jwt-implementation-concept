package com.panut.micro.micronaughti.services.signature.jwt;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import io.jsonwebtoken.Jwts;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class JwtTokenBuilder {
    private static final long preRenew = 1L;


    public static String build(DefaultServiceSignatureConfig config) {


        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(Date.from(Instant.now().plus(
                        config.getRenewMinutes() + preRenew, ChronoUnit.MINUTES
                )))
                .claim("authorities", config.getServiceAuthorities())
                .signWith(config.getServiceKey())
                .compact();
    }
}
