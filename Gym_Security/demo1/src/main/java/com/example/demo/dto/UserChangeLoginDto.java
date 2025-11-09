package com.example.demo.dto;

import lombok.Data;

@Data
public class UserChangeLoginDto {
    private String username;
    private String oldPassword;
    private String newPassword;
}
