package com.panut.micro.sessionservice.application.jwt;


import com.panut.micro.micronaughti.services.signature.jwt.JwtTokenClaim;
import com.panut.micro.sessionservice.application.config.SessionConfig;
import com.panut.micro.sessionservice.application.jwt.body.JwtCreateResponse;
import com.panut.micro.sessionservice.infrastructure.model.UserSession;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Component
@Slf4j
public class AccessTokenBuilder {
    private final SecretKeyProvider secretKeyProvider;
    private final SessionConfig sessionConfig;
    public AccessTokenBuilder(SecretKeyProvider secretKeyProvider,
                              SessionConfig sessionConfig) {
        this.secretKeyProvider = secretKeyProvider;
        this.sessionConfig = sessionConfig;
    }

    public static String randomJwtKey() {
        return UUID.randomUUID().toString();
    }

    private String finalizedJwt(JwtBuilder jwtBuilder) {
        return jwtBuilder.signWith(secretKeyProvider.getSecretKey())
                .compact();
    }

    private JwtBuilder defaultJwt(LocalDateTime expiry,
                                  String sessionId) {
        return Jwts.builder()
                .issuedAt(new Date())
                .issuedAt(Date.from(expiry.toInstant(ZoneOffset.of(
                        sessionConfig.getExpiryBasedTimeZone()
                ))))
                .id(sessionId);
    }

    public String accessToken(UserSession userSession,
                              List<String> userAuthorities) {

        userAuthorities.forEach(a -> log.info("User auths: {}", a));
        return finalizedJwt(
                defaultJwt(userSession.getExpiresAt(),
                        userSession.getId())
                        .claim(JwtTokenClaim.USER_ID_CLAIM,
                                userSession.getUserId())
                        .claim(JwtTokenClaim.USER_ROLE_CLAIM, userAuthorities)
        );
    }
}
