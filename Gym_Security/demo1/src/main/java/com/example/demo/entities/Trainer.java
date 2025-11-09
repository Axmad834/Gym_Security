package com.example.demo.entities;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trainerId;

    @OneToOne(optional=false,cascade = CascadeType.ALL, orphanRemoval = false)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @ManyToOne
    @JoinColumn(name = "specialization_id")
    TrainingType specialization;


    @ManyToMany(mappedBy = "trainers")
    List<Trainee> trainees;


    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private int yearsOfExperience;

    public Trainer() {}

    public Trainer(Long trainerId, String firstName, String lastName,
                   String username, String password,
                   String specialization, int yearsOfExperience) {
        this.trainerId = trainerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.yearsOfExperience = yearsOfExperience;
    }

    // getters & setters
    public Long getTrainerId() { return trainerId; }
    public void setTrainerId(Long trainerId) { this.trainerId = trainerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public TrainingType getSpecialization() { return specialization; }
    public void setSpecialization(TrainingType specialization) { this.specialization = specialization; }

    public int getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<Trainee> getTrainees() {
        return trainees;
    }
    public void setTrainees(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public TrainingType getTrainingType() {
        return specialization;
    }

    public void setTrainingType(TrainingType specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + trainerId +
                ", name='" + firstName + " " + lastName + '\'' +
                ", specialization='" + specialization + '\'' +
                ", years=" + yearsOfExperience +
                '}';
    }
}
