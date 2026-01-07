package com.manikanda.auth_service.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.manikanda.auth_service.model.Auth;
import com.manikanda.auth_service.model.AuthPrincipal;
import com.manikanda.auth_service.repo.AuthRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MyAuthDetailsService implements UserDetailsService {

    private final AuthRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Auth user = userRepo.findByName(username);

        if(user == null) {
            System.out.println("User not found");
            throw new UsernameNotFoundException("User not found");
        }

        return new AuthPrincipal(user);
    }


}
