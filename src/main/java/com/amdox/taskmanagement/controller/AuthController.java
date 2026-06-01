package com.amdox.taskmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amdox.taskmanagement.dto.LoginRequest;
import com.amdox.taskmanagement.entity.User;
import com.amdox.taskmanagement.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // ✅ LOGIN API
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        System.out.println("LOGIN API HIT"); // 🔥 debug

        return userService.login(request);
    }
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        userService.registerUser(user);

        return "User registered successfully";
    }
}