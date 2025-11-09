package com.example.demo.dto;

import com.example.demo.entities.TrainingType;
import lombok.Data;

@Data
public class TrainerShortDto {
    private String Username;
    private String firstName;
    private String lastName;
    private TrainingType specialization;
}
