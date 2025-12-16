package com.banking.account_service.exception;

//Account Not Found Exception
public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(String message){
        super(message);
    }
}
