package com.panut.micro.sessionservice.infrastructure.model;

import com.panut.micro.micronaughti.persistence.UUIDStringBaseEntity;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

@Table("user_sessions")
@Getter
public class UserSession extends UUIDStringBaseEntity implements ValidatedSession  {
    @Column("user_id")
    private String userId;

    @Column("revoked")
    private Boolean revoked;

    @Column("expires_at")
    private LocalDateTime expiresAt;

    @Column("client_address")
    private String clientAddress;

    @Version
    @Column("version")
    private Long version;


    protected UserSession() {

    }

    @Builder
    public UserSession(String userId,
                       LocalDateTime expiresAt,
                       String clientAddress) {
        this.userId = userId;
        this.expiresAt = expiresAt;
        this.clientAddress = clientAddress;
        this.revoked = false;
        setInsert();
    }


    public Mono<UserSession> renewExpiry(LocalDateTime renewed) {
        return Mono.fromSupplier(() -> {
            this.expiresAt = renewed;
            return this;
        }).subscribeOn(Schedulers.boundedElastic());

    }

    public Mono<UserSession> revoke() {
        return Mono.fromSupplier(() -> {
            this.revoked = true;
            return this;
                }).subscribeOn(Schedulers.boundedElastic());

    }



}
