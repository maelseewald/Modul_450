package ch.m450.onlineshop;

public class OnlineShop {
    public double calculatePrice(double price, int quantity, double discount) {
        if (price < 0) {
            throw new IllegalArgumentException("Ungültiger Preis");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Ungültige Menge");
        }
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Ungültiger Rabatt");
        }

        double total = price * quantity;
        double discountAmount = total * discount / 100.0;
        return Math.round((total - discountAmount) * 100.0) / 100.0;
    }

    public double calculateShipping(double orderValue, boolean express) {
        return 5.0;
    }
}
