package com.bank.exception;

public class AccountNotFoundException extends RuntimeException {
    // Constructor
    public AccountNotFoundException(String message) {
        super(message);
    }

}
