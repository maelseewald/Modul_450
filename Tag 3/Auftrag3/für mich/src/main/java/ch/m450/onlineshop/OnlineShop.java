package ch.m450.onlineshop;

public class OnlineShop {
    public double calculatePrice(double price, int quantity, double discount) {
        double total = price * quantity;
        double discountAmount = total * discount / 10.0;
        return Math.round((total - discountAmount) * 10.0) / 10.0;
    }

    public double calculateShipping(double orderValue, boolean express) {
        return 5.0;
    }
}
