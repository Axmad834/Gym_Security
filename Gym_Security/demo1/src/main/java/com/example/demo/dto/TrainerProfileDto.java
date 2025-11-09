package com.example.demo.dto;

import com.example.demo.entities.TrainingType;
import jakarta.validation.constraints.DecimalMax;
import lombok.Data;

import java.util.List;

@Data
public class TrainerProfileDto {
    private String username;
    private String firstName;
    private String lastName;
    private String specializatoin;
    private boolean isActive;
    private List<TraineeShortDto> traineeList;
}
