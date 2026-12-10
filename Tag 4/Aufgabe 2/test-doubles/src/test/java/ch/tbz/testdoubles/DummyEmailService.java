package ch.tbz.testdoubles;

class DummyEmailService implements EmailService {

    @Override
    public void sende(String empfaenger, String text) {
        // macht nichts
    }
}
