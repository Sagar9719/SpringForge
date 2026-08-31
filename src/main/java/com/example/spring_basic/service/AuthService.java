package com.example.spring_basic.service;

import com.example.spring_basic.data.LoginRequest;
import com.example.spring_basic.data.RegisterRequest;
import com.example.spring_basic.data.User;
import com.example.spring_basic.exception.UserNameExistException;
import com.example.spring_basic.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public void register(RegisterRequest request) {
        if(userRepository.existsByUsername(request.username())) {
            throw new UserNameExistException("Username already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        User user = new User(
                request.username(),
                hashedPassword,
                "USER"
        );

        userRepository.save(user);
    }

    public void login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );
    }
}
