package com.masood.shopnow.controller;

import com.masood.shopnow.entity.User;
import com.masood.shopnow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // POST API to save user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // GET API to fetch all users
    @GetMapping
    public java.util.List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @GetMapping("/test")
    public String test() {
        return "Working";
    }
}