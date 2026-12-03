package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void addZweiPositiveZahlen() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void addMitNull() {
        assertEquals(7, calculator.add(7, 0));
    }

    @Test
    void addNegativeZahlen() {
        assertEquals(-5, calculator.add(-2, -3));
    }

    @Test
    void addPositivUndNegativ() {
        assertEquals(1, calculator.add(4, -3));
    }
}
