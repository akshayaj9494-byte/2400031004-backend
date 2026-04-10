package com.example.demo.config;

import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    private String secret = "mysecretkey";

    public String generateToken(String email) {
        return email + "_token"; // temporary (we improve later)
    }
}