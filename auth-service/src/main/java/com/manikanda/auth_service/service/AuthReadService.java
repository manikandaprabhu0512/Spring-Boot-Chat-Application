package com.manikanda.auth_service.service;

import com.manikanda.auth_service.dto.AuthResponse;

public interface AuthReadService {

    AuthResponse findByName(String name);

}
