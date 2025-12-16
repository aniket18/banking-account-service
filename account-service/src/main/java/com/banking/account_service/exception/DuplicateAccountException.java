package com.banking.account_service.exception;


//Duplicate Account Exception
public class DuplicateAccountException extends RuntimeException{

    public DuplicateAccountException(String message){
        super(message);
    }
}
