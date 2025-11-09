package com.example.demo.dto;

import lombok.Data;

@Data
public class TraineesProfileUpdateDto {
    private String username;
    private String firstName;
    private String lastName;
    private String specialization;
    private boolean isActive;
}
