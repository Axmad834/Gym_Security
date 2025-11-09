package com.example.demo.service;


import com.example.demo.dto.*;
import com.example.demo.entities.*;
import com.example.demo.repository.TraineeRepository;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.repository.TrainingTypeRepository;
import jakarta.transaction.Transactional;
import org.slf4j.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class TrainerServiceImpl implements TrainerService {
    private static final Logger log = LoggerFactory.getLogger(TrainerServiceImpl.class);

    private final TrainerRepository trainerRepository;
    private final UsernamePasswordGenerator generator;
    private final PasswordEncoder passwordEncoder;
    private final TraineeRepository traineeRepository;
    private final UserService userService;


    private final TrainingTypeRepository trainingTypeRepository;

    public TrainerServiceImpl(TrainerRepository trainerRepository,
                              PasswordEncoder passwordEncoder,
                              UsernamePasswordGenerator generator,
                              TraineeRepository traineeRepository, TrainingTypeRepository trainingTypeRepository,
                              UserService userService
    ) {
        this.trainerRepository = trainerRepository;
        this.passwordEncoder = passwordEncoder;
        this.generator = generator;
        this.traineeRepository = traineeRepository;
        this.trainingTypeRepository = trainingTypeRepository;
        this.userService = userService;
    }

    @Transactional
    @Override
    public Trainer createTrainer(Trainer trainer) {
        String username = generator.generateUniqueUsername(
                trainer.getFirstName(),
                trainer.getLastName(),
                name -> trainerRepository.findTrainerByUsername(name).isPresent()
        );

        String rawPassword = generator.generatePassword();
        trainer.setUsername(username);
        trainer.setPassword(passwordEncoder.encode(rawPassword));

        Trainer saved = trainerRepository.save(trainer);
        return saved;
    }

    @Override
    public Optional<Trainer> findByUsername(String username) {
        return trainerRepository.findTrainerByUsername(username);
    }

    @Override
    public boolean checkCredentials(String username, String password){
        return trainerRepository.findTrainerByUsername(username)
                .map(trainer -> passwordEncoder.matches(password, trainer.getPassword()))
                .orElse(false);
    }

    @Override
    public Optional<Trainer> changePassword(String username, String newPassword) {
        return trainerRepository.findTrainerByUsername(username)
                .map(trainer -> {trainer.setPassword(passwordEncoder.encode(newPassword));
                    return trainerRepository.save(trainer);});
    }

    @Transactional
    @Override
    public Optional<Trainer> updateTrainer(String username, Trainer updatedTrainer){
        return trainerRepository.findTrainerByUsername(username)
                .map(trainer -> {
                    trainer.setFirstName(updatedTrainer.getFirstName());
                    trainer.setLastName(updatedTrainer.getLastName());
                    trainer.setYearsOfExperience(updatedTrainer.getYearsOfExperience());
                    return trainerRepository.save(trainer);
                });
    }

    @Override
    public Optional<Trainer> activateTrainer(String username) {
        return trainerRepository.findTrainerByUsername(username)
                .map(trainer -> {
                    trainer.getUser().setActive(true);
                    return trainerRepository.save(trainer);
                });
    }

    @Override
    public Optional<Trainer> deactivateTrainer(String username) {
        return trainerRepository.findTrainerByUsername(username)
                .map(trainer -> {
                    trainer.getUser().setActive(false);
                    return trainerRepository.save(trainer);
                });
    }

    @Override
    public List<Trainer> getUnassignedTrainers(String traineeUsername) {
        return trainerRepository.findUnassignedTrainers(traineeUsername);
    }


    //Rest task

    @Override
    public TrainerResponseDto registerTrainer(TrainerRegistrationDto dto){
        TrainingType specialization = trainingTypeRepository.findById(dto.getSpecialization()).orElseThrow(()-> new IllegalArgumentException("Specialization not found with such id"));

        String username = generator.generateUniqueUsername(dto.getFirstName(), dto.getLastName(), name-> trainerRepository.findTrainerByUsername(name).isPresent());


        String rawPassword = generator.generatePassword();

        User user = userService.createUser(username,passwordEncoder.encode(rawPassword), Role.TRAINER);

        Trainer trainer = new Trainer();

        trainer.setFirstName(dto.getFirstName());
        trainer.setLastName(dto.getLastName());
        trainer.setSpecialization(specialization);
        trainer.setPassword(passwordEncoder.encode(rawPassword));
        trainer.setUser(user);

        trainerRepository.save(trainer);


        TrainerResponseDto responseDto = new TrainerResponseDto();

        responseDto.setUsername(username);
        responseDto.setLastName(dto.getLastName());

        return responseDto;
    }

    @Override
    public TrainerProfileDto getTrainerProfile(String username) {
        Trainer trainer = findByUsername(username).orElseThrow(()-> new IllegalArgumentException("Trainer not found with such username"));

        TrainerProfileDto dto = new TrainerProfileDto();

        dto.setUsername(trainer.getUsername());
        dto.setFirstName(trainer.getFirstName());
        dto.setLastName(trainer.getLastName());
        dto.setSpecializatoin(trainer.getTrainingType().getSpecialization());
        dto.setActive(trainer.getUser().isActive());

        List<TraineeShortDto> shortDtos = trainer.getTrainees().stream().map(trainee -> {
            TraineeShortDto shortDto = new TraineeShortDto();

            shortDto.setUsername(trainee.getUsername());
            shortDto.setFirstName(trainee.getFirstName());
            shortDto.setLastName(trainee.getLastName());

            return shortDto;
        }).toList();

        dto.setTraineeList(shortDtos);

        return dto;

    }

    @Override
    public TrainerProfileDto updateTrainerProfile(String username, TrainerProfileUpdateDto updatedDto){
        Trainer trainer = trainerRepository.findTrainerByUsername(username).orElseThrow(()-> new IllegalArgumentException("Trainer not found with such username"));

        trainer.setFirstName(updatedDto.getFirstName());
        trainer.setLastName(updatedDto.getLastName());
        trainer.getTrainingType().setSpecialization(updatedDto.getSpecializatoin());
        trainer.getUser().setActive(updatedDto.isActive());

        trainerRepository.save(trainer);

        TrainerProfileDto dto = new TrainerProfileDto();

        dto.setUsername(trainer.getUsername());
        dto.setLastName(updatedDto.getLastName());
        dto.setFirstName(updatedDto.getFirstName());
        dto.setSpecializatoin(updatedDto.getSpecializatoin());
        dto.setActive(updatedDto.isActive());

        List<TraineeShortDto> shortDtos = trainer.getTrainees().stream().map(trainee -> {
            TraineeShortDto shortDto = new TraineeShortDto();

            shortDto.setUsername(trainee.getUsername());
            shortDto.setFirstName(trainee.getFirstName());
            shortDto.setLastName(trainee.getLastName());
            return shortDto;
        }).toList();

        dto.setTraineeList(shortDtos);

        return dto;
    }

    @Override
    public List<TrainerShortDto> getNotAssignedActiveTrainers(String username) {
        Trainee trainee = traineeRepository.findByUsername(username).orElseThrow(()-> new IllegalArgumentException("Trainee not found with such username"));

        List<Trainer> activeTrainers = trainerRepository.findAllByUserIsActiveTrue();

        List<Trainer> assigned = trainee.getTrainers();

        List<Trainer> notAssigned = activeTrainers.stream()
                .filter(trainer -> !assigned.contains(trainer))
                .toList();

        return notAssigned.stream().map(trainer -> {
            TrainerShortDto shortDto = new TrainerShortDto();

            shortDto.setUsername(trainer.getUsername());
            shortDto.setFirstName(trainer.getFirstName());
            shortDto.setLastName(trainer.getLastName());

            return shortDto;
        }).toList();

    }

    @Override
    public void activateTrainer(String username, boolean activate){
        Trainer trainer = trainerRepository.findTrainerByUsername(username).orElseThrow(()-> new IllegalArgumentException("Trainer not found with such username"));

        trainer.getUser().setActive(activate);

        trainerRepository.save(trainer);
    }










}

//    @Autowired
//    public void setTrainerDao(TrainerDao trainerDao) { this.trainerDao = trainerDao; }
//
//    @Autowired
//    public void setTraineeDao(TraineeDao traineeDao) { this.traineeDao = traineeDao; }
//
//    @Autowired
//    public void setGenerator(UsernamePasswordGenerator generator) { this.generator = generator; }
//
//    @Override
//    public Trainer create(Trainer trainer) {
//        String username = generator.generateUniqueUsername(trainer.getFirstName(), trainer.getLastName(), uname ->
//                trainerDao.findByUsername(uname).isPresent() || traineeDao.findByUsername(uname).isPresent());
//        trainer.setUsername(username);
//        trainer.setPassword(generator.generatePassword());
//        Trainer saved = trainerDao.save(trainer);
//        log.info("Created Trainer: {}", saved);
//        return saved;
//    }
//
//    @Override
//    public Optional<Trainer> findById(Long id) { return trainerDao.findById(id); }
//
//    @Override
//    public Optional<Trainer> findByUsername(String username) { return trainerDao.findByUsername(username); }
//
//    @Override
//    public List<Trainer> findAll() { return trainerDao.findAll(); }

