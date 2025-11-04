package com.sqe2.test;

// Imports for Parameterized Tests
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import com.sqe2.Calculator;

// Standard JUnit 5 Assertions
import static org.junit.jupiter.api.Assertions.assertEquals;


@Tag("integration")
@DisplayName("Task 3: Calculator Data-Driven Tests (CSV)")
public class CalculatorDataDrivenTest {

    // Instantiate the class we are testing
    private final Calculator calculator = new Calculator();

   
    @ParameterizedTest(name = "[{index}] Add: {0} + {1} = {2}")
    @CsvFileSource(resources = "/calculator_add_data.csv", numLinesToSkip = 1, delimiter = ',')
    @DisplayName("Test Addition from CSV File")
    void testAdditionFromCsv(int a, int b, int expectedSum) {
        assertEquals(expectedSum, calculator.add(a, b),
                () -> "Failed for " + a + " + " + b + ". Expected " + expectedSum);
    }

    @ParameterizedTest(name = "[{index}] Subtract: {0} - {1} = {2}")
    @CsvFileSource(resources = "/calculator_subtract_data.csv", numLinesToSkip = 1, delimiter = ',')
    @DisplayName("Test Subtraction from CSV File")
    void testSubtractionFromCsv(int a, int b, int expectedDiff) {
        assertEquals(expectedDiff, calculator.subtract(a, b),
                () -> "Failed for " + a + " - " + b + ". Expected " + expectedDiff);
    }
}