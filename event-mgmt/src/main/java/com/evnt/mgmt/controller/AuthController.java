package com.evnt.mgmt.controller;

import com.evnt.mgmt.entity.User;
import com.evnt.mgmt.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5174")
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        return ResponseEntity.ok(Map.of("message", authService.register(user)));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {       String token = authService.login(credentials.get("email"), credentials.get("password"));
       return ResponseEntity.ok(Map.of("token", token));
    }
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
//        try {
//            String token = authService.login(credentials.get("email"), credentials.get("password"));
//            return ResponseEntity.ok(Map.of("token", token));
//        } catch (Exception e) {
//            return ResponseEntity.status(401).body(Map.of("error", "Invalid email or password"));
//        }
//    }

}