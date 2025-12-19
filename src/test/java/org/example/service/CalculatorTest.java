package org.example.service;

import org.example.model.Parameters;
import org.example.model.RiskLevel;
import org.example.model.Score;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void shouldReturnLowRisk() {
        Parameters p = new Parameters(
                16, 98, false, 36.5, 120, 80, 'A'
        );

        Score score = new Calculator().calculate(p);

        assertEquals(0, score.getTotalScore());
        assertEquals(RiskLevel.LOW, score.getRiskLevel());
    }

    @Test
    void shouldReturnHighRisk() {
        Parameters p = new Parameters(
                30, 90, true, 39.5, 80, 140, 'P'
        );

        Score score = new Calculator().calculate(p);

        assertTrue(score.getTotalScore() >= 7);
        assertEquals(RiskLevel.HIGH, score.getRiskLevel());
    }
}