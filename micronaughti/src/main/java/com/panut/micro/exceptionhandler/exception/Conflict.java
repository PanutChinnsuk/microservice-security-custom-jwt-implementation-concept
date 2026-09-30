package com.panut.micro.exceptionhandler.exception;

public class Conflict extends RuntimeException {
    public Conflict(String message) {
        super(message);
    }
}
