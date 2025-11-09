package com.example.demo.service;


import com.example.demo.dto.TrainingAddDto;
import com.example.demo.entities.Trainee;
import com.example.demo.entities.Trainer;
import com.example.demo.entities.Training;
import com.example.demo.repository.TraineeRepository;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.repository.TrainingRepository;
import jakarta.transaction.Transactional;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TrainingServiceImpl implements TrainingService {
    private static final Logger log = LoggerFactory.getLogger(TrainingServiceImpl.class);

    private final TraineeRepository traineeRepository;
    private final TrainerRepository trainerRepository;
    private final TrainingRepository trainingRepository;

    @Autowired
    public TrainingServiceImpl(TrainingRepository trainingRepository,TraineeRepository traineeRepository,TrainerRepository trainerRepository) {
        this.trainingRepository = trainingRepository;
        this.traineeRepository = traineeRepository;
        this.trainerRepository = trainerRepository;
    }

   @Override
   public Training addTraining(Training training) {
        return trainingRepository.save(training);
   }

    @Override
    public List<Training> getTraineeTrainings(String username, LocalDate fromDate,
                                              LocalDate toDate, String trainerName, String trainingType) {
        return trainingRepository.findTraineeTrainings(username, fromDate, toDate, trainerName, trainingType);
    }

    @Override
    public List<Training> getTrainerTrainings(String username,
                                              LocalDate fromDate,
                                              LocalDate toDate,
                                              String traineeName) {
        return trainingRepository.findTrainerTrainings(username, fromDate, toDate, traineeName);
    }


    @Transactional
    public void updateTraineeTrainers(String traineeUsername, List<Long> trainerIds) {

        Optional<Trainee> optionalTrainee = traineeRepository.findByUsername(traineeUsername);
        if (optionalTrainee.isEmpty()) return;

        Trainee trainee = optionalTrainee.get();

        // delete all old trainee
        List<Training> oldTrainings = trainingRepository.findAll()
                .stream()
                .filter(t -> t.getTrainee().equals(trainee))
                .toList();
        trainingRepository.deleteAll(oldTrainings);

        // create new trainings
        for (Long trainerId : trainerIds) {
            Trainer trainer = trainerRepository.findById(trainerId).orElse(null);
            if (trainer != null) {
                Training training = new Training();
                training.setTrainer(trainer);
                training.setTrainee(trainee);
                training.setTrainingName("New Assignment");
                training.setTrainingDate(LocalDate.now());
                training.setDuration(0);
                trainingRepository.save(training);
            }
        }
    }

    @Override
    @Transactional
    public void addTraining(TrainingAddDto dto){
        Training training = new Training();

        Trainee trainee = traineeRepository.findByUsername(dto.getTraineeUsername())
                .orElseThrow(() -> new RuntimeException("Trainee not found"));
        Trainer trainer = trainerRepository.findTrainerByUsername(dto.getTrainerUsername())
                .orElseThrow(() -> new RuntimeException("Trainer not found"));;

        training.setTrainingName(dto.getTrainingName());
        training.setTrainingDate(dto.getTrainingDate());
        training.setDuration(dto.getDuration());

        trainingRepository.save(training);
    }





}
