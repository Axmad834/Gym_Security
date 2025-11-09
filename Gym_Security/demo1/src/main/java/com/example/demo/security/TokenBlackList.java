package com.example.demo.security;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenBlackList {
    private final Map<String, Instant> blacklist = new ConcurrentHashMap<>();

    public void add(String token, Instant expiresAt){
        blacklist.put(token, expiresAt);
    }

    public boolean isBlackListed(String token){
        Instant now = Instant.now();
        Instant exp = blacklist.get(token);

        if(exp == null){return false;}
        if(exp.isBefore(now)){blacklist.remove(token); return false; }
        return true;
    }
}
