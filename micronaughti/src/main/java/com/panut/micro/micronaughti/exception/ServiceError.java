package com.panut.micro.micronaughti.exception;

public class ServiceError extends RuntimeException {
    public ServiceError(String message) {
        super(message);
    }
}
