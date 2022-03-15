package com.portfolio.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    @Test
    @Timeout(value = 2, unit = TimeUnit.SECONDS)
    void add() {
        assertEquals(4, Calculator.add(2, 2));
    }

    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    void multiply() {
        assertEquals(6, Calculator.multiply(2, 3));
    }
}
