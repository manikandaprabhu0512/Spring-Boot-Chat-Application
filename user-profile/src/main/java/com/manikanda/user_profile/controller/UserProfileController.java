package com.manikanda.user_profile.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manikanda.user_profile.dto.UserProfileRequest;
import com.manikanda.user_profile.dto.UserProfileResponse;
import com.manikanda.user_profile.service.UserProfileService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v1/user-profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @PostMapping("/update")
    public ResponseEntity<UserProfileResponse> update(@RequestBody UserProfileRequest request) {
        try {
            UserProfileResponse response = userProfileService.update(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<UserProfileResponse> findById(@PathVariable String id) {
        return userProfileService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.badRequest().build());
    }
    
    

}
