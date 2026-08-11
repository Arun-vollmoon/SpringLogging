package com.example.SpringScurity.Controller;

import com.example.SpringScurity.Entity.UserEntity;
import com.example.SpringScurity.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserEntity usersave(@RequestBody UserEntity user) {
        return userService.usersave(user);
    }

    @GetMapping("/all")
    public List<UserEntity> getAllUser() {
        return userService.getAllUser();
    }
}