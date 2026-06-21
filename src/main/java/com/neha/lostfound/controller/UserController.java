package com.neha.lostfound.controller;

import com.neha.lostfound.model.User;
import com.neha.lostfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public User saveUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    @GetMapping
    public List<User> getUsers() {
        return service.getAllUsers();
    }
    @PostMapping("/login")
public User login(@RequestBody User user) {

    return service.login(
            user.getEmail(),
            user.getPassword()
    );
}
}