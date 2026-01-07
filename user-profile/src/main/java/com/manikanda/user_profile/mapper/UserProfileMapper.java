package com.manikanda.user_profile.mapper;

import org.springframework.stereotype.Component;

import com.manikanda.user_profile.dto.UserProfileRequest;
import com.manikanda.user_profile.dto.UserProfileResponse;
import com.manikanda.user_profile.model.UserProfile;

@Component
public class UserProfileMapper {

    public UserProfileResponse toResponse(UserProfile profile) {
        return UserProfileResponse.builder()
            .userId(profile.getId())
            .userName(profile.getUserName())
            .email(profile.getEmail())
            .avatarId(profile.getAvatarId())
            .biography(profile.getBiography())
            .locationLatitude(profile.getLocationLatitude())
            .locationLongitude(profile.getLocationLongitude())
            .createdAt(profile.getCreatedAt())
            .build();
    }

    public void toUpdate(UserProfile userProfile, UserProfileRequest request) {
        userProfile.setUserName(request.getUserName());
        userProfile.setEmail(request.getEmail());
        userProfile.setBiography(request.getBiography());
        userProfile.setAvatarId(request.getAvatarId());
        userProfile.setLocationLatitude(request.getLocationLatitude());
        userProfile.setLocationLongitude(request.getLocationLongitude());
    }

}
