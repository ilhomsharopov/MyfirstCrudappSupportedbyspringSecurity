package com.example.springbootjustcrudproject.controller;


import com.example.springbootjustcrudproject.dto.AuthResponse;
import com.example.springbootjustcrudproject.dto.LoginRequest;
import com.example.springbootjustcrudproject.dto.RegisterRequest;
import com.example.springbootjustcrudproject.entity.User;
import com.example.springbootjustcrudproject.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);}


    @PostMapping("/login")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }
 }


