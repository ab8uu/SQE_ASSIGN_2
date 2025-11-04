package com.sqe2;


public class ArrayUtils {

    
    public int findMax(int[] numbers) {
       
        // Add validation to satisfy the test cases
        if (numbers == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Input array cannot be empty");
        }
       
        int max = Integer.MIN_VALUE;
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        return max;
    }

   
    public boolean containsValue(int[] numbers, int valueToFind) {
        if (numbers == null) {
            return false;
        }
        for (int number : numbers) {
            if (number == valueToFind) {
                return true;
            }
        }
        return false;
    }
}