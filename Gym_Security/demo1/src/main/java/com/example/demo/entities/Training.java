package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;


@Entity
public class Training {
    @Id
    private Long trainingId;

    @ManyToOne
    @JoinColumn(name = "trainee_id")
    private Trainee trainee;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;

    @ManyToOne
    @JoinColumn(name = "trainingType_id")
    private TrainingType trainingType;


    private String trainingName;
    private LocalDate trainingDate;
    private int duration; // in minutes

    public Training() {}

    public Training(Long trainingId, Trainee trainee, Trainer trainer,
                    String trainingName, String trainingType,
                    LocalDate trainingDate, int duration) {
        this.trainingId = trainingId;
        this.trainee = trainee;
        this.trainer = trainer;
        this.trainingName = trainingName;
        this.trainingDate = trainingDate;
        this.duration = duration;
    }

    // getters & setters
    public Long getTrainingId() { return trainingId; }
    public void setTrainingId(Long trainingId) { this.trainingId = trainingId; }

    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }

    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }

    public String getTrainingName() { return trainingName; }
    public void setTrainingName(String trainingName) { this.trainingName = trainingName; }


    public LocalDate getTrainingDate() { return trainingDate; }
    public void setTrainingDate(LocalDate trainingDate) { this.trainingDate = trainingDate; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public TrainingType getTrainingType() { return trainingType; }
    public void setTrainingType(TrainingType trainingType) { this.trainingType = trainingType; }

    public Trainer setTrainer() { return trainer; }
    public void getTrainer(Trainer trainer) { this.trainer = trainer; }

    public Trainee setTrainee() { return trainee; }
    public void getTraine(Trainee traine) { this.trainee = traine; }

    @Override
    public String toString() {
        return "Training{" +
                "id=" + trainingId +
                ", name='" + trainingName + '\'' +
                ", date=" + trainingDate +
                ", duration=" + duration +
                '}';
    }
}
