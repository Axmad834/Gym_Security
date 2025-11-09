package com.example.demo.repository;


import com.example.demo.entities.TrainingType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TrainingTypeRepository extends JpaRepository<TrainingType, Long> {
    List<TrainingType> findAll();

    Optional<TrainingType> findById(Long id);
}
