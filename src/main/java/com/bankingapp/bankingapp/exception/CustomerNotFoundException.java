package com.bankingapp.bankingapp.exception;

public class CustomerNotFoundException   extends RuntimeException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}