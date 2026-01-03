package com.backend.developer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAddition() {
        assertEquals(8, calculator.add(5, 3));
        assertEquals(0, calculator.add(-5, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(6, calculator.subtract(10, 4));
        assertEquals(-5, calculator.subtract(0, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(42, calculator.multiply(6, 7));
        assertEquals(0, calculator.multiply(5, 0));
    }

    @Test
    public void testDivision() {
        assertEquals(5.0, calculator.divide(20, 4));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }
}
