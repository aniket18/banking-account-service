package com.banking.account_service.exception;

//Insufficient Balance Exception
public class InsufficientBalanceException extends RuntimeException{

    public InsufficientBalanceException(String message){
        super(message);
    }
}
