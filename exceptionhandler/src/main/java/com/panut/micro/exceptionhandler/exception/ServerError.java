package com.panut.micro.exceptionhandler.exception;

public class ServerError extends RuntimeException {
    public ServerError(String message) {
        super(message);
    }
}
