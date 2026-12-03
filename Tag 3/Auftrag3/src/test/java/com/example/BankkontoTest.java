package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankkontoTest {

    private Bankkonto konto;

    @BeforeEach
    void setUp() {
        konto = new Bankkonto();
    }

    @Test
    void einzahlenErhoehtKontostand() {
        konto.einzahlen(100);
        assertEquals(100, konto.getKontostand(), 0.001);
    }

    @Test
    void einzahlenNegativWirftException() {
        assertThrows(IllegalArgumentException.class, () -> konto.einzahlen(-50));
    }

    @Test
    void abhebenVerringertKontostand() {
        konto.einzahlen(100);
        konto.abheben(30);
        assertEquals(70, konto.getKontostand(), 0.001);
    }

    @Test
    void abhebenNegativWirftException() {
        konto.einzahlen(100);
        assertThrows(IllegalArgumentException.class, () -> konto.abheben(-30));
    }

    @Test
    void abhebenMehrAlsKontostandWirftException() {
        konto.einzahlen(50);
        assertThrows(IllegalStateException.class, () -> konto.abheben(100));
    }
}
