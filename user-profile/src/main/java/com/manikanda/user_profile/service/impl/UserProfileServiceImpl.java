package com.manikanda.user_profile.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.manikanda.user_profile.dto.UserProfileRequest;
import com.manikanda.user_profile.dto.UserProfileResponse;
import com.manikanda.user_profile.mapper.UserProfileMapper;
import com.manikanda.user_profile.model.UserProfile;
import com.manikanda.user_profile.repo.UserProfileRepo;
import com.manikanda.user_profile.service.UserProfileService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepo userProfileRepo;

    private final UserProfileMapper userProfileMapper;

    @Override
    public Optional<UserProfileResponse> findById(String id) {
        return userProfileRepo.findById(id).map(userProfileMapper::toResponse);
    }

    @Override
    public UserProfileResponse update(UserProfileRequest request) {
        UserProfile profile = userProfileRepo.findById(request.getUserProfileId()).orElseThrow(() -> new IllegalArgumentException("User not found with Id: " + request.getUserProfileId()));

        userProfileMapper.toUpdate(profile, request);
        userProfileRepo.save(profile);

        return userProfileMapper.toResponse(profile);
    }

    //TODO: Create a Event Listener to create new UserProfile.

}
