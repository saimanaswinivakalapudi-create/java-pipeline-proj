
package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAddition() {
        assertEquals(15, calculator.add(10, 5));
    }

    @Test
    void testSubtraction() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    void testMultiplication() {
        assertEquals(50, calculator.multiply(10, 5));
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.divide(10, 5));
    }

    @Test
    void testCalculation() {
        assertEquals(15, calculator.calculate(10, 5, '+'));
        assertEquals(5, calculator.calculate(10, 5, '-'));
        assertEquals(50, calculator.calculate(10, 5, '*'));
        assertEquals(2, calculator.calculate(10, 5, '/'));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(
            ArithmeticException.class,
            () -> calculator.divide(10, 0)
        );
    }

    @Test
    void testInvalidOperator() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculate(10, 5, '%')
        );
    }
}
