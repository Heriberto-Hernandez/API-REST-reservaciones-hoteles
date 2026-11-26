package com.example.hotelreservas.service.impl;

import com.example.hotelreservas.model.UserInfo;
import com.example.hotelreservas.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserDetailsService {
    private final UserRepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserInfo userInfo = repo.findByUsername(username);
        return User.builder()
                .username(userInfo.getUsername())
                .password(userInfo.getPassword())
                .roles(userInfo.getRole())
                .build();
    }
}
