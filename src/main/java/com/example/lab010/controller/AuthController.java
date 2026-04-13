package com.example.lab010.controller;

import com.example.lab010.model.User;
import com.example.lab010.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        Optional<User> dbUser = userService.findByUsername(user.getUsername());
        
        if (dbUser.isPresent() && userService.getEncoder().matches(user.getPassword(), dbUser.get().getPassword())) {
            return ResponseEntity.ok("Амжилттай нэвтэрлээ!");
        } else {
            return ResponseEntity.status(401).body("Хэрэглэгчийн нэр эсвэл нууц үг буруу байна.");
        }
    }
}