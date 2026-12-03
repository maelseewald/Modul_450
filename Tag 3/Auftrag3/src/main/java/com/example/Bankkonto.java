package com.example;

/**
 * Ein einfaches Bankkonto.
 *
 * - einzahlen(betrag): Erhöht den Kontostand. Betrag muss grösser als 0 sein,
 *   sonst IllegalArgumentException.
 * - abheben(betrag): Verringert den Kontostand. Betrag muss grösser als 0 sein,
 *   sonst IllegalArgumentException. Reicht das Geld nicht, IllegalStateException.
 */
public class Bankkonto {

    private double kontostand = 0;

    public void einzahlen(double betrag) {
        if (betrag <= 0) {
            throw new IllegalArgumentException("Betrag muss grösser als 0 sein");
        }
        kontostand = kontostand + betrag;
    }

    public void abheben(double betrag) {
        if (betrag <= 0) {
            throw new IllegalArgumentException("Betrag muss grösser als 0 sein");
        }
        if (betrag > kontostand) {
            throw new IllegalStateException("Nicht genug Geld auf dem Konto");
        }
        kontostand = kontostand - betrag;
    }

    public double getKontostand() {
        return kontostand;
    }
}
