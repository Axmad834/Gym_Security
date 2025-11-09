package com.example.demo.controllers;

import com.example.demo.security.JwtService;
import com.example.demo.security.TokenBlackList;
import com.example.demo.service.AuthService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import lombok.Data;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.token.TokenService;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;
    private final TokenBlackList blacklist;

    public AuthController(AuthService authService, JwtService jwtService, TokenBlackList blacklist) {
        this.authService = authService;
        this.jwtService = jwtService;
        this.blacklist = blacklist;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req ){
        String token = authService.login(req.getUsername(), req.getPassword());
        return ResponseEntity.ok(Map.of("token",token));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader(HttpHeaders.AUTHORIZATION) String auth) {
        if(auth != null && auth.startsWith("Bearer ")) {
            String token = auth.substring(7);
            try{
                Jws<Claims> claims = jwtService.parseToken(token);
                Instant exp = claims.getBody().getExpiration().toInstant();
                blacklist.add(token,exp);
            }
            catch(JwtException ignored){}
        }
        return ResponseEntity.noContent().build();
    }




    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }
}
