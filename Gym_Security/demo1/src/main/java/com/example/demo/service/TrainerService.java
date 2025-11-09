package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entities.Trainer;

import java.util.*;

public interface TrainerService {
    Trainer createTrainer(Trainer trainer);

    boolean checkCredentials(String username, String password);
    Optional<Trainer> findByUsername(String username);
    Optional<Trainer> changePassword(String username, String newPassword);
    Optional<Trainer> updateTrainer (String username, Trainer trainer);
    Optional<Trainer> activateTrainer (String username);
    Optional<Trainer> deactivateTrainer (String username);

    List<Trainer> getUnassignedTrainers(String traineeUsername);

    TrainerResponseDto registerTrainer (TrainerRegistrationDto dto);
    TrainerProfileDto getTrainerProfile(String username);

    TrainerProfileDto updateTrainerProfile(String username, TrainerProfileUpdateDto updatedDto);

    List<TrainerShortDto> getNotAssignedActiveTrainers(String username);


    void activateTrainer (String username, boolean active);

}
