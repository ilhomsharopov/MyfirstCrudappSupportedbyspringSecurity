package com.example.springbootjustcrudproject.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String username) {
        super("User topilmadi: " + username);
    }
}