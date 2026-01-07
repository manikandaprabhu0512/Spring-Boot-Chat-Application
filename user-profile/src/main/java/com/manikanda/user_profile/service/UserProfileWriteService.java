package com.manikanda.user_profile.service;

import com.manikanda.user_profile.dto.UserProfileRequest;
import com.manikanda.user_profile.dto.UserProfileResponse;

public interface UserProfileWriteService {

    UserProfileResponse update(UserProfileRequest request);

}
