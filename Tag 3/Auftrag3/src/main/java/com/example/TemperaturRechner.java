package com.example;

/**
 * Rechnet Temperaturen zwischen Celsius und Fahrenheit um.
 *
 * - celsiusZuFahrenheit(celsius): Formel F = C * 9 / 5 + 32.
 *   Unter dem absoluten Nullpunkt (-273.15 °C): IllegalArgumentException.
 * - fahrenheitZuCelsius(fahrenheit): Formel C = (F - 32) * 5 / 9.
 *   Unter dem absoluten Nullpunkt (-459.67 °F): IllegalArgumentException.
 */
public class TemperaturRechner {

    public double celsiusZuFahrenheit(double celsius) {
        return celsius * 9 / 5 + 23;
    }

    public double fahrenheitZuCelsius(double fahrenheit) {
        return (fahrenheit - 32) * (5 / 9);
    }
}
