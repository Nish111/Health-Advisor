package com.healthadvisor.service;

import com.healthadvisor.model.Advice;
import com.healthadvisor.repository.AdviceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdviceServiceTest {

    @Mock
    private AdviceRepository adviceRepository;

    @InjectMocks
    private AdviceService adviceService;

    @Test
    void getAdvice_withValidKeyword_returnsAdvice() {
        // Arrange
        String keyword = "apple";
        String message = "An apple a day keeps the doctor away.";
        when(adviceRepository.findByKeywordIgnoreCase(keyword)).thenReturn(Optional.of(new Advice(keyword, message)));

        // Act
        String result = adviceService.getAdvice(keyword);

        // Assert
        assertEquals(message, result);
    }

    @Test
    void getAdvice_withUnknownKeyword_returnsDefaultFallback() {
        // Arrange
        String keyword = "unknown";
        when(adviceRepository.findByKeywordIgnoreCase(keyword)).thenReturn(Optional.empty());

        // Act
        String result = adviceService.getAdvice(keyword);

        // Assert
        assertEquals("General Health Tip by Default: Valid keywords are apple, exercise, water, sleep, stress.",
                result);
    }

    @Test
    void getAdvice_withNullInput_returnsGenericTip() {
        // Act
        String result = adviceService.getAdvice(null);

        // Assert
        assertEquals("General Health Tip: Stay hydrated and eat balanced meals.", result);
    }

    @Test
    void getAdvice_withEmptyInput_returnsGenericTip() {
        // Act
        String result = adviceService.getAdvice("   ");

        // Assert
        assertEquals("General Health Tip: Stay hydrated and eat balanced meals.", result);
    }
}
