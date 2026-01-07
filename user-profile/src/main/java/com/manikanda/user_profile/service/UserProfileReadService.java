package com.manikanda.user_profile.service;

import java.util.Optional;

import com.manikanda.user_profile.dto.UserProfileResponse;

public interface UserProfileReadService {

    Optional<UserProfileResponse> findById(String id);

}
