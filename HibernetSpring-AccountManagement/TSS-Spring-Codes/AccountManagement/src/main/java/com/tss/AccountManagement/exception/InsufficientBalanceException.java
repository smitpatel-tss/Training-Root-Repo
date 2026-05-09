package com.tss.AccountManagement.exception;

import org.springframework.http.HttpStatus;

public class InsufficientBalanceException extends ApplicationException{

    public InsufficientBalanceException(){
        super("Balance is not sufficient","INSUFFICIENT_BALANCE", HttpStatus.BAD_REQUEST);
    }
}
