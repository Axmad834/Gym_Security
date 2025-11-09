package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TraineeRegistrationRequestDto {
    private String firstName;
    private String lastName;
    private LocalDate datOfBirth;
    private String address;

}
