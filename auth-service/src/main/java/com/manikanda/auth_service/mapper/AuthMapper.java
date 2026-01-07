package com.manikanda.auth_service.mapper;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.manikanda.auth_service.dto.AuthRequest;
import com.manikanda.auth_service.dto.AuthResponse;
import com.manikanda.auth_service.model.Auth;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthMapper {

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public Auth toEntity(AuthRequest userRequest) {
        return Auth.builder()
            .name(userRequest.getName())
            .email(userRequest.getEmail())
            .password(encoder.encode(userRequest.getPassword()))
            .build();
    }

    public AuthResponse toResponse(Auth user) {
        return AuthResponse.builder()
            .id(user.getId())
            .name(user.getName())
            .email(user.getEmail())
            .createdAt(user.getCreatedAt())
            .build();
    }

    

}
