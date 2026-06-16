package com.sahil.volunteer_management_system.service;

import org.springframework.stereotype.Service;

import com.sahil.volunteer_management_system.entity.User;
import com.sahil.volunteer_management_system.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public User save(User user){
        return userRepository.save(user);
    }
}