package com.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(15, calculator.add(10, 5));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(5, calculator.subtract(10, 5));
    }
}
