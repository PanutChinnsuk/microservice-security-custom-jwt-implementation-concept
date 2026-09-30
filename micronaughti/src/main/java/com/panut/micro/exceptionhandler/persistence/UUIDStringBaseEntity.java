package com.panut.micro.exceptionhandler.persistence;

import jakarta.validation.constraints.NotBlank;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;

import java.util.UUID;

public abstract class UUIDStringBaseEntity implements Persistable<String> {
    @Id
    @NotBlank
    @Column("id")
    private String id;

    @Transient
    private boolean isNew = false;



    @Override
    public @Nullable String getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return isNew;
    }


    public void setInsert() {
        isNew = true;
        id = UUID.randomUUID().toString();
    }
}
