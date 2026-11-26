public class Rabatt {

    static double rabatt(double preis) {
        if (preis <= 0) throw new IllegalArgumentException("Ungültiger Preis");
        if (preis < 15000) return 0;
        if (preis <= 20000) return 5;
        if (preis < 25000) return 7;
        return 8.5;
    }
}
