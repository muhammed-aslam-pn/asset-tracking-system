package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    // ✅ REGISTER
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        // check if user already exists
        if (repo.findByUsername(user.getUsername()).isPresent()) {
            return "Username already exists";
        }

        repo.save(user);
        return "User Registered Successfully";
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dbUser.getPassword().equals(user.getPassword())) {
            return "Login Successful";
        } else {
            return "Invalid Password";
        }
    }

    // ✅ LOGOUT
    @PostMapping("/logout")
    public String logout() {
        return "Logout Successful";
    }
}