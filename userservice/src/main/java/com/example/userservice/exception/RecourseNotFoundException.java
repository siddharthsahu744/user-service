package com.example.userservice.exception;

public class RecourseNotFoundException extends RuntimeException{
    public RecourseNotFoundException(String msg){
        super(msg);
    }
}
