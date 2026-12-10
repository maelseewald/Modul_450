package ch.tbz.mockito;

public class BestellService {

    private final PreisRepository preisRepository;

    public BestellService(PreisRepository preisRepository) {
        this.preisRepository = preisRepository;
    }

    public double berechneGesamtpreis(String artikel, int menge) {
        if (menge <= 0) {
            throw new IllegalArgumentException("Menge muss grösser als 0 sein");
        }
        double preis = preisRepository.findePreis(artikel);
        return preis * menge;
    }
}
