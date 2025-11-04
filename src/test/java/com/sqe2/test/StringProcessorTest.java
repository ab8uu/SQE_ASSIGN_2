package com.sqe2.test;

import com.sqe2.StringProcessor; // Make sure this package matches
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag; // Import for tagging
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


@Tag("fast")
@DisplayName("Task 2: StringProcessor Tests (ECP/BVA)")
public class StringProcessorTest {

    private final StringProcessor processor = new StringProcessor();

    // --- Tests for reverse() ---

    @Test
    @DisplayName("Reverse: Basic string")
    void testReverseBasicString() {
        assertEquals("olleh", processor.reverse("hello"));
    }

    @Test
    @DisplayName("Reverse: Empty string (Boundary)")
    void testReverseEmptyString() {
        assertEquals("", processor.reverse(""));
    }

    @Test
    @DisplayName("Reverse: Single character (Boundary)")
    void testReverseSingleCharacter() {
        assertEquals("a", processor.reverse("a"));
    }

    @Test
    @DisplayName("Reverse: String with spaces")
    void testReverseStringWithSpaces() {
        assertEquals(" olleh", processor.reverse("hello "));
    }
    
    @Test
    @DisplayName("Reverse: Null input")
    void testReverseNull() {
        assertNull(processor.reverse(null));
    }

    // --- Tests for isPalindrome() ---

    @Test
    @DisplayName("Palindrome: Valid simple palindrome (e.g., racecar)")
    void testIsPalindromePositiveBasic() {
        assertTrue(processor.isPalindrome("racecar"));
    }

    @Test
    @DisplayName("Palindrome: Valid mixed-case (e.g., Madam)")
    void testIsPalindromePositiveMixedCase() {
        assertTrue(processor.isPalindrome("Madam"));
    }

    @Test
    @DisplayName("Palindrome: Valid with spaces/punctuation (e.g., A man, a plan...)")
    void testIsPalindromePositiveWithSpacesAndChars() {
        assertTrue(processor.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    @DisplayName("Palindrome: Invalid string (e.g., hello)")
    void testIsPalindromeNegative() {
        assertFalse(processor.isPalindrome("hello"));
    }

    @Test
    @DisplayName("Palindrome: Empty string (Boundary)")
    void testIsPalindromeEmptyString() {
        assertTrue(processor.isPalindrome("")); // An empty string is a palindrome
    }

    @Test
    @DisplayName("Palindrome: Single character (Boundary)")
    void testIsPalindromeSingleCharacter() {
        assertTrue(processor.isPalindrome("a"));
    }

    @Test
    @DisplayName("Palindrome: Null input (Boundary/Invalid)")
    void testIsPalindromeNullInput() {
        assertFalse(processor.isPalindrome(null));
    }
}

