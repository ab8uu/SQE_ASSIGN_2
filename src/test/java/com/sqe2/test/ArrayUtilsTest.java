package com.sqe2.test;

import com.sqe2.ArrayUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag; // Import for tagging
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


@Tag("slow")
@DisplayName("Task 2: ArrayUtils Tests (ECP/BVA)")
public class ArrayUtilsTest {

    private final ArrayUtils arrayUtils = new ArrayUtils();

    // --- Tests for findMax() ---

    @Test
    @DisplayName("findMax: Valid array with max in middle")
    void testFindMaxBasic() {
        int[] numbers = {1, 5, 3, 2};
        assertEquals(5, arrayUtils.findMax(numbers));
    }

    @Test
    @DisplayName("findMax: Valid array with max at start")
    void testFindMaxAtStart() {
        int[] numbers = {10, 5, 3, 2};
        assertEquals(10, arrayUtils.findMax(numbers));
    }

    @Test
    @DisplayName("findMax: Valid array with max at end")
    void testFindMaxAtEnd() {
        int[] numbers = {1, 5, 3, 20};
        assertEquals(20, arrayUtils.findMax(numbers));
    }
    
    @Test
    @DisplayName("findMax: Array with all negative numbers")
    void testFindMaxAllNegative() {
        int[] numbers = {-10, -5, -3, -20};
        assertEquals(-3, arrayUtils.findMax(numbers));
    }

    @Test
    @DisplayName("findMax: Array with single element (Boundary)")
    void testFindMaxSingleElement() {
        int[] numbers = {42};
        assertEquals(42, arrayUtils.findMax(numbers));
    }

    @Test
    @DisplayName("findMax: Null array (Boundary/Invalid)")
    void testFindMaxNullArray() {
        // Asserts that an IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            arrayUtils.findMax(null);
        });
    }

    @Test
    @DisplayName("findMax: Empty array (Boundary/Invalid)")
    void testFindMaxEmptyArray() {
        int[] numbers = {};
        // Asserts that an IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            arrayUtils.findMax(numbers);
        });
    }

    // --- Tests for containsValue() ---

    @Test
    @DisplayName("containsValue: Value is present")
    void testContainsValuePositive() {
        int[] numbers = {1, 2, 3, 4, 5};
        assertTrue(arrayUtils.containsValue(numbers, 3));
    }

    @Test
    @DisplayName("containsValue: Value is not present")
    void testContainsValueNegative() {
        int[] numbers = {1, 2, 3, 4, 5};
        assertFalse(arrayUtils.containsValue(numbers, 10));
    }
    
    @Test
    @DisplayName("containsValue: Null array (Boundary)")
    void testContainsValueNullArray() {
        assertFalse(arrayUtils.containsValue(null, 5));
    }
}

