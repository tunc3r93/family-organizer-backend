package com.tunc3r93.familyapp.controller;

import com.tunc3r93.familyapp.entity.User;
import com.tunc3r93.familyapp.enums.Role;
import com.tunc3r93.familyapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final UserRepository userRepository;

    @PostMapping("/user")
    public User createUser() {

        User user = User.builder()
                .email("test@test.com")
                .password("1234")
                .role(Role.USER)
                .build();

        return userRepository.save(user);
    }
}