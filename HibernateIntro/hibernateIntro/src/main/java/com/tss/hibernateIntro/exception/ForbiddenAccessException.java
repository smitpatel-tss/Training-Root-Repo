package com.tss.hibernateIntro.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenAccessException extends ApplicationException{
    public ForbiddenAccessException(String message){
        super(message,"ACCESS_DENIED", HttpStatus.FORBIDDEN);
    }
}
