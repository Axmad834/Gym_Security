package com.example.demo.dto;


import com.example.demo.entities.Trainer;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class TraineeProfileDto {
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String Address;
    private boolean isActive;
    private List<TrainerShortDto> trainersList;
}
