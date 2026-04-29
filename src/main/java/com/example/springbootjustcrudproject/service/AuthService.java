package com.example.springbootjustcrudproject.service;


import com.example.springbootjustcrudproject.dto.AuthResponse;
import com.example.springbootjustcrudproject.dto.LoginRequest;
import com.example.springbootjustcrudproject.dto.RegisterRequest;
import com.example.springbootjustcrudproject.entity.Role;
import com.example.springbootjustcrudproject.entity.User;
import com.example.springbootjustcrudproject.exception.UsernameAlreadyExistsException;
import com.example.springbootjustcrudproject.repository.UserRepository;
import com.example.springbootjustcrudproject.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public String register(RegisterRequest registerRequest) {
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new UsernameAlreadyExistsException(registerRequest.getUsername());
        }
        User user = User.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(Role.USER)
                .build();

    userRepository.save(user);
    return "Muvaffaqiyatli ro'yxatdan o'tdingiz";
    }

    public AuthResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        String token = jwtUtil.generateToken(loginRequest.getUsername());
        return new AuthResponse(token);
    }
}
