package com.example.demo.controllers;

import com.example.demo.dto.*;
import com.example.demo.service.TrainerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }


    @PostMapping("/register")
    public ResponseEntity<TrainerResponseDto> registerTrainer(@RequestBody TrainerRegistrationDto dto) {
        TrainerResponseDto responseDto = trainerService.registerTrainer(dto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/profile/{username}")
    public TrainerProfileDto getTrainerProfile(@PathVariable String username) {
        return trainerService.getTrainerProfile(username);
    }

    @PutMapping("/update/{username}")
    public TrainerProfileDto updateTrainerProfile(@PathVariable String username, @RequestBody TrainerProfileUpdateDto dto) {
        TrainerProfileDto responseDto = trainerService.updateTrainerProfile(username, dto);
        return responseDto;
    }

    @GetMapping("/unassigned")
    public List<TrainerShortDto> getNotAssignedTrainers(@PathVariable String username) {
        return trainerService.getNotAssignedActiveTrainers(username);
    }

    @PutMapping("/activate/{username}")
    public ResponseEntity<?> activateTrainer(@PathVariable String username) {
        trainerService.activateTrainer(username);
        return ResponseEntity.ok().build();
    }







}
