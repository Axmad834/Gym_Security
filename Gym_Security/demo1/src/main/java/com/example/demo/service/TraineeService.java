package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entities.Trainee;
import com.example.demo.entities.Trainer;

import java.util.*;

public interface TraineeService {
    boolean checkCredentials(String username, String password);

    Trainee createTrainee(Trainee trainee);
    Optional<Trainee> findByUsername(String username);
    Optional<Trainee> changePassword(String username, String newPassword);



    Optional<Trainee> activateTrainee(String username);
    Optional<Trainee> deactivateTrainee(String username);



    void deleteTrainee(String username);


    TraineeResponseDto registerTrainee(TraineeRegistrationRequestDto request);

    TraineeProfileDto getTraineeProfile(String username);



    TraineeProfileResponseDto updateTraineeProfile(String username, TraineeProfileUpdateDto updatedDto);


    List<TrainerShortDto>  updateTrainerList(String username, List<String> trainersUsername);


    void activateTrainee (String username,boolean active);
}