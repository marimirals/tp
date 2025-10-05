package com.example.demo.controllers;

import com.example.demo.security.JwtUtil;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/v2/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    @Autowired
    private MessageSource messageSource;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username) {

        return jwtUtil.generateToken(username);
    }
}
