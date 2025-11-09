package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TrainingAddDto {
    private String trainerUsername;
    private String traineeUsername;
    private String trainingName;
    private LocalDate trainingDate;
    private int duration;
}
