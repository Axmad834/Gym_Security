package com.example.demo.service;

import com.example.demo.entities.Trainee;
import com.example.demo.repository.TraineeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TraineeServiceImplTest {

    @Mock
    private TraineeRepository traineeRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UsernamePasswordGenerator generator;

    @InjectMocks
    private TraineeServiceImpl traineeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void checkCredentials_ShouldReturnFalse_WhenUserNotFound() {
        when(traineeRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());

        boolean result = traineeService.checkCredentials("nonexistent", "test");

        assertThat(result).isFalse();
    }
}
