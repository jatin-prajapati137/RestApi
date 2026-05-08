package com.demo.RestApi.Demo.Exceptions;

// CustomException
public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }
}
