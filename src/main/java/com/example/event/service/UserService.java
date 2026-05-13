package com.example.event.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.event.model.User;
import com.example.event.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User register(User u) {
        return repo.save(u);
    }

    public User login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password).orElse(null);
    }
}