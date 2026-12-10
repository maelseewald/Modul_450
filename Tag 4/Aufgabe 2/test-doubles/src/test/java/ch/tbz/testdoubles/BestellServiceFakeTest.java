package ch.tbz.testdoubles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BestellServiceFakeTest {

    @Test
    void bestellen_sendetMail() {
        FakeEmailService fakeEmail = new FakeEmailService();
        BestellService service = new BestellService(fakeEmail);

        service.bestellen("kunde@example.com");

        // Der Fake hat die Mail gespeichert statt sie zu verschicken
        assertEquals("kunde@example.com", fakeEmail.gesendetAn.get(0));
    }
}
