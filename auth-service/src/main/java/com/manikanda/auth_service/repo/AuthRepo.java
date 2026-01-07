package com.manikanda.auth_service.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manikanda.auth_service.model.Auth;


@Repository
public interface AuthRepo extends JpaRepository<Auth, Long> {

    Auth findByName(String name);
    
    Optional<Auth> findByEmail(String email);

    Boolean existsByEmail(String email);

}
