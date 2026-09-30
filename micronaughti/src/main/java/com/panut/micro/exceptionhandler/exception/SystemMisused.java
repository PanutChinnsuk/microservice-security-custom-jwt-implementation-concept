package com.panut.micro.exceptionhandler.exception;

public class SystemMisused extends RuntimeException {
    public SystemMisused(String message) {
        super(message);
    }
}
