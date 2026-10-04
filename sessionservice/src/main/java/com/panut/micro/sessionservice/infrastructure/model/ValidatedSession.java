package com.panut.micro.sessionservice.infrastructure.model;

import java.time.LocalDateTime;

public interface ValidatedSession {
    LocalDateTime getExpiresAt();
    String getId();
    String getUserId();
    Boolean getRevoked();
    String getClientAddress();
}
