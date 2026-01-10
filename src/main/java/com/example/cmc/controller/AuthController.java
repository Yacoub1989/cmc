package com.example.cmc.controller;

import com.example.cmc.model.AppUser;
import com.example.cmc.repository.UserRepository;
import com.example.cmc.service.AppUserDetailsService;
import com.example.cmc.service.JwtService;
import com.example.cmc.security.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private  AuthenticationManager authManager;
    @Autowired
    private  AppUserDetailsService uds;
    @Autowired
    private  JwtService jwtService;
    @Autowired
    private  UserRepository repo;
    @Autowired
    private  PasswordEncoder encoder;



    public record LoginRequest(String username, String password) {}
    public record LoginResponse(String token, String username, String role) {}

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        UserDetails user = uds.loadUserByUsername(req.username());
        String token = jwtService.generate(user);

        String role = jwtService.extractRole(token); // "ROLE_DOCTEUR"
        return new LoginResponse(token, req.username(), role);
    }

    // ✅ endpoint simple pour créer un user (à sécuriser/retirer après)
    public record RegisterRequest(String username, String password, Role role) {}

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {
        if (repo.findByUsername(req.username()).isPresent()) return "USERNAME_EXISTS";
        repo.save(new AppUser(req.username(), encoder.encode(req.password()), req.role()));
        return "OK";
    }
}
