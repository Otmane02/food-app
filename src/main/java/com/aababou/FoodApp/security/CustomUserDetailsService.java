package com.aababou.FoodApp.security;

import com.aababou.FoodApp.auth_users.entity.User;
import com.aababou.FoodApp.auth_users.repositories.UserRepository;
import com.aababou.FoodApp.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/*
author otman
    */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new NotFoundException("User Not Found"));
        return AuthUser.builder()
                .user(user)
                .build();
    }
}
