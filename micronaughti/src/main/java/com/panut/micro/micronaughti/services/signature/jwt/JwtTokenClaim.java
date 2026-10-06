package com.panut.micro.micronaughti.services.signature.jwt;

import com.panut.micro.micronaughti.services.config.DefaultServiceSignatureConfig;
import com.panut.micro.micronaughti.services.config.SessionApiKey;
import com.panut.micro.micronaughti.services.signature.UserSignature;
import com.panut.micro.micronaughti.services.signature.jwt.info.UserTokenInfo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import javax.crypto.SecretKey;
import java.util.List;

@Slf4j
public class JwtTokenClaim {
    public static final String USER_ROLE_CLAIM = "roles";
    public static final String USER_ID_CLAIM = "userId";
    public static final String SERVICE_AUTHORITY_CLAIM = "serviceAuthorities";


    private static Claims validate(String token,
                                   SecretKey secretKey) {
        Claims claims = Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims;
    }

    public static Mono<Claims> getValidatedService(String token) {
        return Mono.fromSupplier(() -> {
            try {
                Claims claims = validate(token,
                        DefaultServiceSignatureConfig.getServiceKey());
                log.debug("Successfully turned service authority token into validated claims.");
                return claims;
            }catch (Exception e) {
                log.error("Failed to get validated claims from service authority token. "
                        + e.getLocalizedMessage());
                return null;
            }
        });
    }

    public static Mono<Claims> getValidatedUser(String token) {
        return Mono.fromSupplier(() -> {
            try {
                Claims claims = validate(token,
                        SessionApiKey.get());
                log.debug("Successfully turned user authority token into validated claims.");
                return claims;
            }catch (Exception e) {
                log.error("Failed to get validated claims from user authority token. "
                        + e.getLocalizedMessage());
                return null;
            }
        });
    }

    public static Mono<List<String>> getServiceAuthority(Claims claims) {
        return Mono.fromSupplier(() -> {
            List<String> list =  claims.get(SERVICE_AUTHORITY_CLAIM, List.class);

            if (list == null || list.isEmpty()) {
                throw new IllegalStateException("Service Authority List is null or empty.");
            }

            return list;
        }).subscribeOn(Schedulers.boundedElastic());
    }



    public static Mono<UserSignature> toUserSignature(Claims claims) {
        return Mono.fromSupplier(() -> {
            List<String> userRoles = claims.get(USER_ROLE_CLAIM, List.class);

            return new UserSignature(userRoles);
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public static Mono<UserTokenInfo> getTokenId(Claims claims) {
        return Mono.fromSupplier(() -> {
            String sessionId = claims.getId();
            String userId = claims.get(USER_ID_CLAIM, String.class);
            if (userId == null) throw new IllegalStateException("userId claim does not exist" +
                    " from validated user token.");

            return new UserTokenInfo(sessionId, userId);
        }).subscribeOn(Schedulers.boundedElastic());
    }





}
