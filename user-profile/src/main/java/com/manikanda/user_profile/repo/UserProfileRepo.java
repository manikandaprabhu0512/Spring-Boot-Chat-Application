package com.manikanda.user_profile.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.manikanda.user_profile.model.UserProfile;

public interface UserProfileRepo extends MongoRepository<UserProfile, String> {

    Optional<UserProfile> findById(String id);

}
