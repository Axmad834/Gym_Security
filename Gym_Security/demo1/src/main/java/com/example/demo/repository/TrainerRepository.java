package com.example.demo.repository;

import com.example.demo.entities.Trainer;
import com.example.demo.entities.Training;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TrainerRepository extends JpaRepository<Trainer,Long> {
    Optional<Trainer> findTrainerByUsername(String username);

    @Query("""
    SELECT tr FROM Trainer tr
    WHERE tr.trainerId NOT IN (
        SELECT t.trainer.trainerId FROM Training t WHERE t.trainee.username = :username
    )
""")
    List<Trainer> findUnassignedTrainers(@Param("username") String username);


    List<Trainer> findAllByUserIsActiveTrue();



    List<Trainer> findAllByUsernameIn(List<String> usernames);


    //we wont use it instead we can do save() in service class - easier
//    @Modifying
//    @Transactional
//    @Query("UPDATE Trainer t SET t.password = :newPassword WHERE t.user.username = :username")
//    int changePassword(@Param("username") String username,
//                       @Param("newPassword") String newPassword);
}
