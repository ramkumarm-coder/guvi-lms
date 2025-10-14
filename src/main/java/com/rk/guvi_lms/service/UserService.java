package com.rk.guvi_lms.service;

import com.rk.guvi_lms.model.Course;
import com.rk.guvi_lms.model.User;
import com.rk.guvi_lms.repository.CourseRepository;
import com.rk.guvi_lms.repository.UserRepository;
import com.rk.guvi_lms.security.AppUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("USer not found!"));
    }

    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
}
