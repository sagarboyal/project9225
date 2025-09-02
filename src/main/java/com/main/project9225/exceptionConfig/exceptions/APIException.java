package com.main.project9225.exceptionConfig.exceptions;


public class APIException extends RuntimeException {
    public APIException() {}
    public APIException(String message) {
        super(message);
    }
}
