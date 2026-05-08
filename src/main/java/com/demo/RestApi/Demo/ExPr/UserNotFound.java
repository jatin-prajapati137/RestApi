package com.demo.RestApi.Demo.ExPr;

public class UserNotFound  extends RuntimeException{
    public UserNotFound(String message) {
        super(message);
    }
}
