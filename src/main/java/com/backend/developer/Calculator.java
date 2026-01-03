package com.backend.developer;


/**
 * Week 1, Day 1: Simple Calculator
 * Purpose: Verify environment, Java syntax, JUnit testing
 */
public class Calculator {

    public static void main(String[] args) {
        System.out.println("=== Java Backend Journey Started ===");
        Calculator calc = new Calculator();

        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("10 - 4 = " + calc.subtract(10, 4));
        System.out.println("6 * 7 = " + calc.multiply(6, 7));
        System.out.println("20 / 4 = " + calc.divide(20, 4));

        System.out.println("=== Environment Ready! ===");
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero not allowed");
        }
        return (double) a / b;
    }
}
