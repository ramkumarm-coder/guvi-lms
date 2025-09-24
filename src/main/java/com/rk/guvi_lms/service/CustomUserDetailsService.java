package com.rk.guvi_lms.service;

import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.repository.UserRepository;
import com.rk.guvi_lms.security.AppUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

//        return new org.springframework.security.core.userdetails.User(
//                user.getUsername(),
//                user.getPassword(),
//                user.isActive(),
//                true,
//                true,
//                true,
//                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
//        );
        return new AppUser(user);
    }
}