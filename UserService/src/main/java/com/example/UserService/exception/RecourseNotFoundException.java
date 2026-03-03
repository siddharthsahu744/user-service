package com.example.UserService.exception;

public class RecourseNotFoundException extends RuntimeException{
    public RecourseNotFoundException(String msg){
        super(msg);
    }
}
