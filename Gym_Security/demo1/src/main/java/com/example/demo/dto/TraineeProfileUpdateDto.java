package com.example.demo.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class TraineeProfileUpdateDto {
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String address;
    private boolean isActive;
}
