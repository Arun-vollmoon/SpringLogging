package com.example.SpringScurity.service;

import com.example.SpringScurity.Entity.UserEntity;
import com.example.SpringScurity.Repo.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private userRepository userRepository;
    public List<UserEntity> getAllUser() {
        return userRepository.findAll();
    }

    public UserEntity usersave(UserEntity user) {
        return userRepository.save(user);
    }
}
