package ch.tbz.testdoubles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BestellServiceDummyTest {

    @Test
    void berechneRabatt_mitDummy() {
        // Dummy übergeben, wird nicht benutzt
        BestellService service = new BestellService(new DummyEmailService());

        // 10 % Rabatt ab 100 CHF: 200 = 20
        assertEquals(20.0, service.berechneRabatt(200.0), 0.001);
    }
}
