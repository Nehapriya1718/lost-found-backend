package com.neha.lostfound.service;

import com.neha.lostfound.model.User;
import com.neha.lostfound.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User saveUser(User user) {
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }
    public User login(String email, String password) {
    return repository.findByEmailAndPassword(email, password);
}
}