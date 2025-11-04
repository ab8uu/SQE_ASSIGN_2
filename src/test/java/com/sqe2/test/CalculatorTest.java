package com.sqe2.test;

import com.sqe2.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer; // Import for ordering
import org.junit.jupiter.api.Tag;             // Import for tagging
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder; // Import for ordering

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("fast")
@TestMethodOrder(MethodOrderer.DisplayName.class)
@DisplayName("Task 2: Calculator Unit Tests")
public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("A) Test Addition (Positive Numbers)")
    void testAdditionPositive() {
        assertEquals(15, calculator.add(10, 5));
    }

    @Test
    @DisplayName("B) Test Addition (Negative Numbers)")
    void testAdditionNegative() {
        assertEquals(-15, calculator.add(-10, -5));
    }

    @Test
    @DisplayName("C) Test Addition (Mixed Numbers)")
    void testAdditionMixed() {
        assertEquals(5, calculator.add(10, -5));
    }

    @Test
    @DisplayName("D) Test Addition (Zero Boundary)")
    void testAdditionWithZero() {
        assertEquals(10, calculator.add(10, 0));
    }

    @Test
    @DisplayName("E) Test Subtraction (Positive Numbers)")
    void testSubtractionPositive() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    @DisplayName("F) Test Subtraction (Negative Result)")
    void testSubtractionNegativeResult() {
        assertEquals(-5, calculator.subtract(5, 10));
    }

    @Test
    @DisplayName("G) Test Subtraction (Zero Boundary)")
    void testSubtractionWithZero() {
        assertEquals(10, calculator.subtract(10, 0));
    }
}

