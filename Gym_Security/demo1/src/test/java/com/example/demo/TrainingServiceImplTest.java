package com.example.demo;

import com.example.demo.entities.Training;
import com.example.demo.repository.TrainingRepository;
import com.example.demo.service.TrainingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class TrainingServiceImplTest {

    @Mock
    private TrainingRepository trainingRepository;

    @InjectMocks
    private TrainingServiceImpl trainingService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addTraining_ShouldSaveTraining() {
        Training training = new Training();
        training.setTrainingName("Morning Cardio");

        when(trainingRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Training saved = trainingService.addTraining(training);

        assertThat(saved.getTrainingName()).isEqualTo("Morning Cardio");
        verify(trainingRepository, times(1)).save(training);
    }
}
