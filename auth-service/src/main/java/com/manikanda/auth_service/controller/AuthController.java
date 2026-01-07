package com.manikanda.auth_service.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

import com.manikanda.auth_service.dto.AuthLoginRequest;
import com.manikanda.auth_service.dto.AuthRequest;
import com.manikanda.auth_service.dto.AuthResponse;
import com.manikanda.auth_service.service.JWTService;
import com.manikanda.auth_service.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService userService;

    private final AuthenticationManager authManager;

    private final JWTService jwtService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody AuthRequest userRequest) {
        try {
            AuthResponse userResponse = userService.register(userRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> Login(@Valid @RequestBody AuthLoginRequest user) {
        System.out.println("Login Clicked");

        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(), user.getPassword()));

        if(authentication.isAuthenticated()) {
            AuthResponse founduser = userService.findByName(user.getName());
            String Token = jwtService.generateToken(founduser.getId(), founduser.getName());
            System.out.println("Token: " + Token);
            return ResponseEntity.ok(founduser);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

}
