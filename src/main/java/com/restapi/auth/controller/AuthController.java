package com.restapi.auth.controller;


import com.restapi.auth.dto.AuthRequest;
import com.restapi.auth.dto.AuthResponse;
import com.restapi.auth.dto.RegisterRequest;
import com.restapi.auth.entity.User;
import com.restapi.auth.repository.UserRepository;
import com.restapi.auth.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository repo;
    @Autowired private PasswordEncoder encoder;
    @Autowired private JwtService jwt;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest req) {
        if (repo.findByEmail(req.getEmail()).isPresent())
            return ResponseEntity.status(409).body("Email already exists");

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setName(req.getName());
        user.setRole(User.Role.USER);

        repo.save(user);

        return ResponseEntity.ok("Registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        User user = repo.findByEmail(req.email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(req.password, user.getPassword()))
            throw new RuntimeException("Invalid credentials");

        String token = jwt.generateToken(user);

        return ResponseEntity.ok(new AuthResponse(token, user.getRole().name()));
    }
}
