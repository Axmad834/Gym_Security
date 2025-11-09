package com.example.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;



@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final TokenBlackList blackList;

    public JwtAuthFilter(JwtService jwtService, UserDetailsService userDetailsService, TokenBlackList blackList) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.blackList = blackList;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, java.io.IOException {

        String path = request.getServletPath();
        // 🔓 Пути, которые не требуют JWT
        if (path.equals("/auth/login") ||
                path.equals("/auth/logout") ||
                path.equals("/api/trainees/register") ||
                path.equals("/api/trainers/register")) {
            chain.doFilter(request, response);
            return;
        }


        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (!blackList.isBlackListed(token)) {
                try {
                    Jws<Claims> claims = jwtService.parseToken(token);
                    String username = claims.getBody().getSubject();
                    UserDetails user = userDetailsService.loadUserByUsername(username);
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            user, null, user.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                } catch (JwtException ex) {
                    // invalid/expired token – no auth set
                }
            }
        }
        chain.doFilter(request, response);
    }
}
