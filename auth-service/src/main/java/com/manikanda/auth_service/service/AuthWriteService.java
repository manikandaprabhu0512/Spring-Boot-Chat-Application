package com.manikanda.auth_service.service;

import com.manikanda.auth_service.dto.AuthRequest;
import com.manikanda.auth_service.dto.AuthResponse;

public interface AuthWriteService {
    AuthResponse register(AuthRequest userRequest);
}
