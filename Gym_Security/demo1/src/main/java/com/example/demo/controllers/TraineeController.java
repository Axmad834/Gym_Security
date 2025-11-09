package com.example.demo.controllers;

import com.example.demo.dto.*;
import com.example.demo.repository.TraineeRepository;
import com.example.demo.service.TraineeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainees")
public class TraineeController {
    private final TraineeService traineeService;
    private final TraineeRepository traineeRepository;

    public TraineeController(TraineeService traineeService, TraineeRepository traineeRepository) {
        this.traineeService = traineeService;
        this.traineeRepository = traineeRepository;
    }

    @PostMapping("/register")
    ResponseEntity<TraineeResponseDto> registerTrainee(@RequestBody TraineeRegistrationRequestDto request) {
        TraineeResponseDto response = traineeService.registerTrainee(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/profile")
    ResponseEntity<?> getTraineeProfile(@RequestParam String username) {
        TraineeProfileDto response = traineeService.getTraineeProfile(username);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{username}")
    TraineeProfileResponseDto updateTraineeProfile(@PathVariable String username, @RequestBody TraineeProfileUpdateDto newProfile) {
        TraineeProfileResponseDto response = traineeService.updateTraineeProfile(username, newProfile);
        return response;
    }

    @DeleteMapping("/delete/{username}")
    ResponseEntity<?> deleteTraineeProfile(@PathVariable String username) {
        traineeRepository.delete(traineeRepository.findByUsername(username).orElseThrow());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/updateList/{username}")
    List<TrainerShortDto> updateTraineeList(@PathVariable String username, @RequestBody List<String> trainerList) {
        return traineeService.updateTrainerList(username, trainerList);
    }

    @PatchMapping("/setActive/{username}")
    ResponseEntity<?> activateTrainee(@PathVariable String username, @RequestBody Boolean active) {
        traineeService.activateTrainee(username, active);
        return ResponseEntity.ok().build();
    }


}