package com.collegites.AuthService.controller;

import com.collegites.AuthService.model.LoginRequest;
import com.collegites.AuthService.model.RegisterRequest;
import com.collegites.AuthService.service.AuthService;
import com.collegites.AuthService.service.TokenBlacklistService;
import com.collegites.AuthService.utility.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Date;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final TokenBlacklistService blacklistService;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthController(AuthService authService, TokenBlacklistService blacklistService) {
        this.authService = authService;
        this.blacklistService = blacklistService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request) {
        String response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String username = jwtUtil.validateTokenAndGetUsername(token);
            return ResponseEntity.ok("Token valid for user: " + username);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
        }
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7).trim();

            Date expirationDate = jwtUtil.extractExpiration(token);
            long expirationTime = expirationDate.getTime() - System.currentTimeMillis();

            if (expirationTime > 0) {
                blacklistService.blacklistToken(token, expirationTime);
            }
        }

        SecurityContextHolder.clearContext();
        return ResponseEntity.ok("Logged out successfully!");
    }


}
