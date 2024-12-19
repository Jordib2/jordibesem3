package org.jordisem3.jordisemester3.Controller;

import org.jordisem3.jordisemester3.Dtos.LoginRequest;

import org.jordisem3.jordisemester3.Configuration.Security.JwtUtil;
import org.jordisem3.jordisemester3.Dtos.LoginResponse;
import org.jordisem3.jordisemester3.Dtos.RegisterRequest;
import org.jordisem3.jordisemester3.LogicLayer.Services.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        boolean isAuthenticated = userService.authenticate(loginRequest.getUsername(), loginRequest.getPassword());

        if (isAuthenticated) {
            // Generate JWT
            String token = jwtUtil.generateToken(
                    loginRequest.getUsername(),
                    userService.getUserId(loginRequest.getUsername()),
                    userService.getRoles(loginRequest.getUsername())
            );

            return ResponseEntity.ok(new LoginResponse(token));
        } else {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        if (userService.userExists(registerRequest.getUsername())) {
            return ResponseEntity.status(400).body("Username already exists");
        }

        try {
            userService.registerUser(registerRequest);
            return ResponseEntity.status(201).body("User registered successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("An error occurred during registration");
        }
    }

}