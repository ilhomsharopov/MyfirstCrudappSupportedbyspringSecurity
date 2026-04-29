package com.example.springbootjustcrudproject.exception;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String username) {
        super("Username band: " + username);
    }
}