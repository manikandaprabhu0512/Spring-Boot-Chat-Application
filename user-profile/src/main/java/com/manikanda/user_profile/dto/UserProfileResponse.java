package com.manikanda.user_profile.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileResponse {

    private String userId;

    private String userName;

    private String email;

    private String password;

    private String biography;

    private String avatarId;

    private String locationLatitude;

    private String locationLongitude;

    private LocalDateTime createdAt;

}
