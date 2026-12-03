package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TemperaturRechnerTest {

    private static final double DELTA = 0.001;

    private TemperaturRechner rechner;

    @BeforeEach
    void setUp() {
        rechner = new TemperaturRechner();
    }

    // celsiusZuFahrenheit

    @Test
    void nullGradCelsiusSind32Fahrenheit() {
        assertEquals(32.0, rechner.celsiusZuFahrenheit(0), DELTA);
    }

    @Test
    void hundertGradCelsiusSind212Fahrenheit() {
        assertEquals(212.0, rechner.celsiusZuFahrenheit(100), DELTA);
    }

    @Test
    void celsiusUnterNullpunktWirftException() {
        assertThrows(IllegalArgumentException.class, () -> rechner.celsiusZuFahrenheit(-300));
    }

    // fahrenheitZuCelsius

    @Test
    void zweihundertzwoelfFahrenheitSind100Celsius() {
        assertEquals(100.0, rechner.fahrenheitZuCelsius(212), DELTA);
    }

    @Test
    void zweiunddreissigFahrenheitSind0Celsius() {
        assertEquals(0.0, rechner.fahrenheitZuCelsius(32), DELTA);
    }

    @Test
    void fahrenheitUnterNullpunktWirftException() {
        assertThrows(IllegalArgumentException.class, () -> rechner.fahrenheitZuCelsius(-500));
    }
}
