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
        kontostand = kontostand + betrag;
    }

    public void abheben(double betrag) {
        kontostand = kontostand + betrag;
    }

    public double getKontostand() {
        return kontostand;
    }
}
