package com.example.springbootjustcrudproject.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(Long id) {
        super("Post topilmadi: " + id);
    }
}