package com.example.demo.dto;


import com.example.demo.entities.TrainingType;
import lombok.Data;

@Data
public class TrainerProfileUpdateDto {
    private String username;
    private String firstName;
    private String lastName;
    private String specializatoin;
    private boolean isActive;
}
