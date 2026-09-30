package com.panut.micro.exceptionhandler.exception;

public class Forbidden extends RuntimeException {
    public Forbidden(String message) {
        super(message);
    }
}
