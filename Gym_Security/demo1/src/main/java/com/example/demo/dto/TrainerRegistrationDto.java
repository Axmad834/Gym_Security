package com.example.demo.dto;

import com.example.demo.entities.TrainingType;
import lombok.Data;

@Data
public class TrainerRegistrationDto {
    private String firstName;
    private String lastName;
    private String rawPassword;

    private Long specialization;
}
