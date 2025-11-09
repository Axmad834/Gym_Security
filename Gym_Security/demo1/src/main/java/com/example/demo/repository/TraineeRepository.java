package com.example.demo.repository;

import com.example.demo.entities.Trainee;
import com.example.demo.entities.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TraineeRepository extends JpaRepository<Trainee,Long> {
    Optional<Trainee> findByUsername(String username);


    void deleteByUsername(String username);


}
