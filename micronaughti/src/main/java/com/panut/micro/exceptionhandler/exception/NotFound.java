package com.panut.micro.exceptionhandler.exception;

public class NotFound extends RuntimeException {
    public NotFound(String message) {
        super(message);
    }
}
