package ch.tbz.testdoubles;

import java.util.ArrayList;
import java.util.List;

class FakeEmailService implements EmailService {

    List<String> gesendetAn = new ArrayList<>();

    @Override
    public void sende(String empfaenger, String text) {
        // kein Netzwerk, nur speichern
        gesendetAn.add(empfaenger);
    }
}
