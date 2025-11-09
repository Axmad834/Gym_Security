package com.example.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;


@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String firstName;
    private String lastName;
    private String username;

    @Column(nullable = false)
    private String password;

    private boolean isActive;

    private boolean confirmed;
    private String confirmation;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    private Integer failedAttempts;
    private Instant lockedUntil;

    public User() {}

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getUsername(){
        return username;
    }

    public void setPassword(String password) { this.password = password; }

    public String getPassword(){
        return password;
    }

    public void setActive(boolean isActive){
        this.isActive = isActive;
    }
    public boolean isActive(){
        return isActive;
    }


    public void setConfirmation(String confirmation){
        this.confirmation = confirmation;
    }
    public String getConfirmation(){
        return confirmation;
    }

    public void setConfirmed(){
        this.confirmed = true;
    }

    public boolean isConfirmed(){
        return confirmed;
    }

    public void setLockedUntil(Instant lockedUntil){
        this.lockedUntil = lockedUntil;
    }

    public Instant getLockedUntil(){
        return lockedUntil;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Integer getFailedAttempts() {
        return failedAttempts;
    }
    public void setFailedAttempts(Integer failedAttempts) {
        this.failedAttempts = failedAttempts;
    }



}
