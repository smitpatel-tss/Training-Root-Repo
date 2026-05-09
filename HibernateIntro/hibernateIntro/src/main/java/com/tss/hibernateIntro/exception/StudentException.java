package com.tss.hibernateIntro.exception;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class StudentException extends Exception{
    private final String message;

    public String getMessage(){
        return message;
    }
}
