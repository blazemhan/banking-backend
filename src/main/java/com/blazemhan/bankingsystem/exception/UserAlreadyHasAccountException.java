package com.blazemhan.bankingsystem.exception;

public class UserAlreadyHasAccountException extends RuntimeException {

    public UserAlreadyHasAccountException(String message) {
        super(message);

    }
}
