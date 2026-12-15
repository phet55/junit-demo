package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private GradeCalculator gradeCalculator;

    @BeforeEach
    void setUp() {
        gradeCalculator = new GradeCalculator();
    }

    @ParameterizedTest
    @CsvSource({
        "0, F",
        "49, F",
        "50, D",
        "59, D",
        "60, C",
        "69, C",
        "70, B",
        "79, B",
        "80, A",
        "100, A"
    })
    void testCalculateGradeValidScores(int score, String expectedGrade) {
        assertEquals(expectedGrade, gradeCalculator.calculateGrade(score));
    }

    @ParameterizedTest
    @CsvSource({"-1", "101"})
    void testCalculateGradeInvalidScores(int invalidScore) {
        assertThrows(IllegalArgumentException.class,
            () -> gradeCalculator.calculateGrade(invalidScore));
    }
}