package com.example.demo;

import com.example.demo.entities.Trainer;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.service.TrainerServiceImpl;
import com.example.demo.service.UsernamePasswordGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TrainerServiceImplTest {

    @Mock
    private TrainerRepository trainerRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UsernamePasswordGenerator generator;

    @InjectMocks
    private TrainerServiceImpl trainerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createTrainer_ShouldGenerateUsernameAndPassword() {
        Trainer trainer = new Trainer();
        trainer.setFirstName("John");
        trainer.setLastName("Smith");

        when(generator.generateUniqueUsername(any(), any(), any())).thenReturn("john.smith");
        when(generator.generatePassword()).thenReturn("1234");
        when(passwordEncoder.encode(any())).thenReturn("encoded1234");
        when(trainerRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Trainer savedTrainer = trainerService.createTrainer(trainer);

        assertThat(savedTrainer.getUsername()).isEqualTo("john.smith");
        assertThat(savedTrainer.getPassword()).isEqualTo("encoded1234");

        verify(trainerRepository, times(1)).save(trainer);
    }

    @Test
    void checkCredentials_ShouldReturnTrue_WhenPasswordMatches() {
        Trainer trainer = new Trainer();
        trainer.setUsername("john.smith");
        trainer.setPassword("encoded1234");

        when(trainerRepository.findTrainerByUsername("john.smith")).thenReturn(Optional.of(trainer));
        when(passwordEncoder.matches("1234", "encoded1234")).thenReturn(true);

        boolean result = trainerService.checkCredentials("john.smith", "1234");

        assertThat(result).isTrue();
    }
}
