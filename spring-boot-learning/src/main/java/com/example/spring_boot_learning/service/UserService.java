package com.example.spring_boot_learning.service;

import org.springframework.stereotype.Service;

import com.example.spring_boot_learning.models.UserEntity;
import com.example.spring_boot_learning.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity createUser(UserEntity userEntity) {
        return userRepository.save(userEntity);
    }

    public UserEntity getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> {
                    return new RuntimeException("user is empty");
                });
    }
}
