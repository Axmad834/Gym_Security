package com.example.demo.service;

import com.example.demo.entities.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
@Transactional
public class AuthService {
    private final AuthenticationManager authManager;
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(AuthenticationManager authManager, UserRepository repo, PasswordEncoder encoder, JwtService jwt) {
        this.authManager = authManager;
        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public String login(String username, String password) {
        User user = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username + " not found"));

        if(user.getLockedUntil() != null && user.getLockedUntil().isAfter(Instant.now())){
            throw new LockedException("Account locked until " + user.getLockedUntil());
        }

        try{
            authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
            user.setFailedAttempts(0);
            user.setLockedUntil(null);
            repo.save(user);
            return jwt.generateToken(user.getUsername(), user.getRole());
        }
        catch(AuthenticationException exception){
            int attempts = Optional.ofNullable(user.getFailedAttempts()).orElse(0) + 1;
            user.setFailedAttempts(attempts);
            if(attempts > 5){
                user.setLockedUntil(Instant.now().plus(5, ChronoUnit.MINUTES));
                user.setFailedAttempts(0);
            }
            repo.save(user);
            throw exception;
        }

    }
}
