package com.example.springbootjustcrudproject.exception;

public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException() {
        super("Bu amalni bajarishga ruxsatingiz yo'q");
    }
}