package com.example.jdbctemplate.exception;

public class BankException extends RuntimeException {

    private final int status;

    public BankException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}