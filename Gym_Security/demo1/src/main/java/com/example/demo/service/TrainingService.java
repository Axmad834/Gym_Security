package com.example.demo.service;

import com.example.demo.dto.TrainingAddDto;
import com.example.demo.entities.Training;

import java.time.LocalDate;
import java.util.*;

public interface TrainingService {

    Training addTraining(Training training);
    List<Training> getTraineeTrainings(String username, LocalDate fromDate,
                                       LocalDate toDate, String trainerName, String trainingType);


    List<Training> getTrainerTrainings(String username,
                                       LocalDate fromDate,
                                       LocalDate toDate,
                                       String traineeName);



    void addTraining(TrainingAddDto dto);
}
