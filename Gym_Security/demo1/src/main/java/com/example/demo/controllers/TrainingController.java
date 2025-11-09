package com.example.demo.controllers;

import com.example.demo.dto.TrainingAddDto;
import com.example.demo.entities.Training;
import com.example.demo.repository.TrainingRepository;
import com.example.demo.service.TrainingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/training")
public class TrainingController {
    private final TrainingService trainingService;

    public  TrainingController(TrainingService trainingService){
        this.trainingService = trainingService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTraining(@RequestBody TrainingAddDto dto) {
        trainingService.addTraining(dto);
        return ResponseEntity.ok().build();
    }
}
