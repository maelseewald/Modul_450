package ch.tbz.testdoubles;

public class BestellService {

    private final EmailService emailService;

    public BestellService(EmailService emailService) {
        this.emailService = emailService;
    }

    public double berechneRabatt(double betrag) {
        if (betrag >= 100) {
            return betrag * 0.10;
        }
        return 0.0;
    }

    public void bestellen(String kundenEmail) {
        emailService.sende(kundenEmail, "Danke für Ihre Bestellung");
    }
}
