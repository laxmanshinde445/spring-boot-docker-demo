package com.SpringBootDockerDemo.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBootDockerDemo.demo.Repository.UserRepository;
import com.SpringBootDockerDemo.demo.entity.User;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/saveUser")
    public User saveUser(@RequestBody User user) {

        return userRepository.save(user);
    }

    @GetMapping("/getAllUsers")
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }
}