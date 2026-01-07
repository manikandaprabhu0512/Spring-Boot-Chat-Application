package com.manikanda.auth_service.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manikanda.auth_service.dto.AuthRequest;
import com.manikanda.auth_service.dto.AuthResponse;
import com.manikanda.auth_service.mapper.AuthMapper;
import com.manikanda.auth_service.model.Auth;
import com.manikanda.auth_service.repo.AuthRepo;
import com.manikanda.auth_service.service.AuthService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService{

    private final AuthRepo repo;

    private final AuthMapper userMapper;

    @Override
    public AuthResponse register(AuthRequest userRequest) {
        if(repo.existsByEmail(userRequest.getEmail())) {
            throw new IllegalArgumentException("User with email: " + userRequest.getEmail() + " is already Present");
        }

        Auth user = userMapper.toEntity(userRequest);
        Auth savedUser = repo.save(user);
        //Send an Event to UserProfile Service to create new profile for user.
        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse findByName(String name) {
        Auth user = repo.findByName(name);
        System.out.println("UserId: " + user.getId());
        return userMapper.toResponse(user);
    }

}
