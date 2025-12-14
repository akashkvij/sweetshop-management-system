package com.kata.sweetshop.controller;


import com.kata.sweetshop.dto.AuthRequest;
import com.kata.sweetshop.dto.Role;
import com.kata.sweetshop.entity.User;
import com.kata.sweetshop.repository.UserRepository;
import com.kata.sweetshop.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Convert String -> Enum
        Role role = request.getRole() == null
                ? Role.USER
                : Role.valueOf(request.getRole().toUpperCase());

        user.setRole(role);

        userRepository.save(user);
        return "User Registered";
    }


    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        String token = jwtService.generateToken(request.getUsername());
        return Map.of("token", token);
    }
}