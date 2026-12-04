package com.bankingapp.bankingapp.exception;

public class DuplicateEmailException  extends RuntimeException{
    public DuplicateEmailException(String message){
        super(message);
    }

}
