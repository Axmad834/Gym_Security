package com.example.demo.service;


import com.example.demo.dto.UserChangeLoginDto;
import com.example.demo.dto.UserLoginRequestDto;
import com.example.demo.entities.Role;
import com.example.demo.entities.User;
import org.springframework.http.ResponseEntity;

public interface UserService {
    public boolean login(UserLoginRequestDto userLoginRequestDto);

    public boolean changePassword(UserChangeLoginDto changeLoginDto);

    public User createUser(String username, String rawPassword, Role role);

}
