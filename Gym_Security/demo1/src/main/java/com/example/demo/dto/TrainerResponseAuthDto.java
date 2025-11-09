package com.example.demo.dto;

import lombok.Data;

@Data
public class TrainerResponseAuthDto {
    private String username;
    private String lastName;
    private String confirmationCode; // new: send to user for confirmation
}
