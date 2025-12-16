package com.banking.account_service.exception;

public class UnAuthorizedAccountAccessException extends RuntimeException{
    public UnAuthorizedAccountAccessException(String message){
        super(message);
    }
}
