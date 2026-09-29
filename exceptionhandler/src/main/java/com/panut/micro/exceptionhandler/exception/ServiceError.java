package com.panut.micro.exceptionhandler.exception;

public class ServiceError extends RuntimeException {
    public ServiceError(String message) {
        super(message);
    }
}
