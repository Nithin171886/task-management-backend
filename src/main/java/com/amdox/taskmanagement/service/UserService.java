package com.amdox.taskmanagement.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.amdox.taskmanagement.dto.LoginRequest;
import com.amdox.taskmanagement.entity.User;
import com.amdox.taskmanagement.repository.UserRepository;
import com.amdox.taskmanagement.util.JwtUtil;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ REGISTER USER (ENCODE PASSWORD 🔥)
    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // ✅ LOGIN USER (SECURE WAY 🔥)
    public String loginUser(String email, String password) {

        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            return "User Not Found";
        }

        User user = userOptional.get();

        // 🔥 Use passwordEncoder instead of equals
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "Invalid Password";
        }

        // ✅ Generate JWT
        return jwtUtil.generateToken(email);
    }
    

    // ✅ Clean method for controller use
    public String login(LoginRequest request) {
        return loginUser(request.getEmail(), request.getPassword());
    }
}