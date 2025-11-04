package com.sqe2;
public class Calculator {
 
    public int add(int a, int b) {
        return a + b;
    }
 
    public int subtract(int a, int b) {
        return a - b;
    }
 
    public static void main(String[] args) {

        Calculator calc = new Calculator();
        
        int result1 = calc.add(10, 5);
        System.out.println("10 + 5 = " + result1 + " (Expect 15)");

        int result2 = calc.subtract(20, 8);
        System.out.println("20 - 8 = " + result2 + " (Expect 12)");
      
    }
}
