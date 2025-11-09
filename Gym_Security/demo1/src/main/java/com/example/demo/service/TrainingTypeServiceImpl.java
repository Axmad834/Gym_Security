package com.example.demo.service;

import com.example.demo.dto.TrainingTypeDto;
import com.example.demo.repository.TrainingRepository;
import com.example.demo.repository.TrainingTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingTypeServiceImpl implements TrainingTypeService {
    private final TrainingTypeRepository repository;

    public TrainingTypeServiceImpl(TrainingTypeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TrainingTypeDto> getTrainingType(){

        return repository.findAll().stream().map(trainingType ->{
            TrainingTypeDto dto = new TrainingTypeDto();

            dto.setId(trainingType.getId());
            dto.setSpecialization(trainingType.getSpecialization());

            return dto;
        }).toList();


    }
}
