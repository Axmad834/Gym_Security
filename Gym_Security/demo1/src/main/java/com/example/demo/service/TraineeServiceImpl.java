package com.example.demo.service;


import com.example.demo.dto.*;
import com.example.demo.entities.Role;
import com.example.demo.entities.Trainee;
import com.example.demo.entities.Trainer;
import com.example.demo.entities.User;
import com.example.demo.repository.TraineeRepository;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.repository.TrainingRepository;
import jakarta.transaction.Transactional;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.*;

@Service
public class TraineeServiceImpl implements TraineeService {
    private static final Logger log = LoggerFactory.getLogger(TraineeServiceImpl.class);

    private final TraineeRepository traineeRepository;

    private final PasswordEncoder passwordEncoder;
    private final UsernamePasswordGenerator generator;

    private final TrainerRepository trainerRepository;
    private final TrainingRepository trainingRepository;

    private final UserService userService;

    @Autowired
    public TraineeServiceImpl(TraineeRepository traineeRepostory, PasswordEncoder passwordEncoder, UsernamePasswordGenerator generator, TrainingRepository trainingRepository , TrainerRepository trainerRepository, UserService userService) {
        this.traineeRepository = traineeRepostory;
        this.passwordEncoder = passwordEncoder;
        this.generator = generator;
        this.trainingRepository = trainingRepository;
        this.trainerRepository = trainerRepository;
        this.userService = userService;
    }

    @Transactional
    public Trainee createTrainee(Trainee trainee) {
        String username = generator.generateUniqueUsername(
                trainee.getFirstName(),
                trainee.getLastName(),
                name -> traineeRepository.findByUsername(name).isPresent()
        );

        String rawPassword = generator.generatePassword();
        trainee.setUsername(username);
        trainee.setPassword(passwordEncoder.encode(rawPassword));
        trainee.getUser().setActive(true);

        return traineeRepository.save(trainee);
    }

    @Override
    public Optional<Trainee> findByUsername(String username) {
        return traineeRepository.findByUsername(username);
    }

    @Override
    public Optional<Trainee> changePassword(String username, String newPassword) {
        return traineeRepository.findByUsername(username)
                .map(trainee -> { trainee.setPassword(passwordEncoder.encode(newPassword));
                return traineeRepository.save(trainee);});
    }

    @Override
    public boolean checkCredentials(String username, String password) {
        return traineeRepository.findByUsername(username)
                .map(trainee -> passwordEncoder.matches(password, trainee.getPassword()))
                .orElse(false);
    }




    @Override
    public Optional<Trainee> activateTrainee(String username) {
        return traineeRepository.findByUsername(username)
                .map(trainee -> {
                    trainee.getUser().setActive(true);
                    return traineeRepository.save(trainee);
                });
    }

    @Override
    public Optional<Trainee> deactivateTrainee(String username) {
        return traineeRepository.findByUsername(username)
                .map(trainee -> {
                    trainee.getUser().setActive(false);
                    return traineeRepository.save(trainee);
                });
    }

    @Override
    public void deleteTrainee(String username) {
         Trainee trainee = traineeRepository.findByUsername(username).orElseThrow(()->new RuntimeException("Trainee not found"));
         traineeRepository.delete(trainee);
    }

    @Override
    public TraineeResponseDto registerTrainee(TraineeRegistrationRequestDto request){
         String username = generator.generateUniqueUsername(
                 request.getFirstName(),
                 request.getLastName(),
                 name -> traineeRepository.findByUsername(name).isPresent()
         );

         String rawPassword = generator.generatePassword();

         User user = userService.createUser(username, rawPassword, Role.TRAINEE);

         Trainee trainee = new Trainee();

         trainee.setFirstName(request.getFirstName());
         trainee.setLastName(request.getLastName());
         trainee.setDateOfBirth(request.getDatOfBirth());
         trainee.setAddress(request.getAddress());
         trainee.setUsername(username);
         trainee.setPassword(passwordEncoder.encode(rawPassword));

         trainee.setUser(user);

         traineeRepository.save(trainee);

         TraineeResponseDto response = new TraineeResponseDto();
        response.setFirstName(trainee.getFirstName());
        response.setLastName(trainee.getLastName());

        return response;

    }

    @Override
    public TraineeProfileDto getTraineeProfile(String username) {
        Optional<Trainee> trainee = traineeRepository.findByUsername(username);

        if(!trainee.isPresent()){
            throw new RuntimeException("Trainee not found with such username");
        }

        TraineeProfileDto dto = new TraineeProfileDto();

        dto.setFirstName(trainee.get().getFirstName());
        dto.setLastName(trainee.get().getLastName());
        dto.setBirthDate(trainee.get().getDateOfBirth());
        dto.setAddress(trainee.get().getAddress());
        dto.setActive(trainee.get().getUser().isActive());


        List<TrainerShortDto> trainersList = trainee.get().getTrainers().stream().map(trainer -> {
            TrainerShortDto tDto = new TrainerShortDto();
            tDto.setUsername(trainer.getUsername());
            tDto.setFirstName(trainer.getFirstName());
            tDto.setLastName(trainer.getLastName());
            tDto.setSpecialization(trainer.getTrainingType());
            return tDto;
        }).toList();



        dto.setTrainersList(trainersList);

        return dto;

    }



    @Override
    @Transactional
    public TraineeProfileResponseDto updateTraineeProfile(String username, TraineeProfileUpdateDto updatedDto){

        Trainee trainee = traineeRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Trainee not found"));




        trainee.setFirstName(updatedDto.getFirstName());
        trainee.setLastName(updatedDto.getLastName());
        trainee.setDateOfBirth(updatedDto.getBirthDate());
        trainee.setAddress(updatedDto.getAddress());
        trainee.setUsername(trainee.getUsername());

        traineeRepository.save(trainee);


        TraineeProfileResponseDto dto = new TraineeProfileResponseDto();

        dto.setUsername(trainee.getUsername());
        dto.setFirstName(updatedDto.getFirstName());
        dto.setLastName(updatedDto.getLastName());
        dto.setActive(updatedDto.isActive());
        dto.setAddress(updatedDto.getAddress());
        dto.setBirthDate(updatedDto.getBirthDate());

        List<TrainerShortDto> shortDtos = trainee.getTrainers().stream().map(trainer -> {
            TrainerShortDto tDto = new TrainerShortDto();

            tDto.setUsername(trainer.getUsername());
            tDto.setFirstName(trainer.getFirstName());
            tDto.setLastName(trainer.getLastName());
            tDto.setSpecialization(trainer.getTrainingType());
            return tDto;
        }).toList();

        dto.setTrainersList(shortDtos);

        return dto;


    }

    @Override
    public List<TrainerShortDto> updateTrainerList(String username, List<String> trainersUsername) {
        Trainee trainee = traineeRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Trainee not found"));

        List<Trainer> newTrainers = trainerRepository.findAllByUsernameIn(trainersUsername);

        trainee.setTrainers(newTrainers);
        traineeRepository.save(trainee);

        return newTrainers.stream().map(trainer ->{
            TrainerShortDto shortDto = new TrainerShortDto();

            shortDto.setUsername(trainer.getUsername());
            shortDto.setFirstName(trainer.getFirstName());
            shortDto.setLastName(trainer.getLastName());

            return shortDto;
        }).toList();


    }

    @Override
    public void activateTrainee (String username, boolean active) {
        Trainee trainee = traineeRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Trainee not found"));

        trainee.getUser().setActive(active);
        traineeRepository.save(trainee);
    }











}
