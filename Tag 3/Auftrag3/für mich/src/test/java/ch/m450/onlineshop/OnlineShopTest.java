package ch.m450.onlineshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OnlineShopTest {

    private static final double DELTA = 0.001;

    private OnlineShop shop;

    @BeforeEach
    void setUp() {
        shop = new OnlineShop();
    }

    // calculatePrice

    @Test
    void preisMalMengeMinusRabatt() {
        assertEquals(90.0, shop.calculatePrice(50, 2, 10), DELTA);
    }

    @Test
    void preisNullIstGueltig() {
        assertEquals(0.0, shop.calculatePrice(0, 1, 0), DELTA);
    }

    @Test
    void negativerPreisWirftException() {
        assertThrows(IllegalArgumentException.class, () -> shop.calculatePrice(-1, 1, 0));
    }

    @Test
    void mengeNullWirftException() {
        assertThrows(IllegalArgumentException.class, () -> shop.calculatePrice(20, 0, 0));
    }

    @Test
    void rabatt100IstGueltig() {
        assertEquals(0.0, shop.calculatePrice(20, 1, 100), DELTA);
    }

    @Test
    void preisWirdAufZweiNachkommastellenGerundet() {
        assertEquals(1.23, shop.calculatePrice(1.234, 1, 0), DELTA);
    }

    // calculateShipping

    @Test
    void versandUnter100Kostet5() {
        assertEquals(5.0, shop.calculateShipping(50, false), DELTA);
    }

    @Test
    void versandAb100IstGratis() {
        assertEquals(0.0, shop.calculateShipping(100, false), DELTA);
    }

    @Test
    void versandUeber100IstGratis() {
        assertEquals(0.0, shop.calculateShipping(150, false), DELTA);
    }

    @Test
    void bestellwertNullIstGueltig() {
        assertEquals(5.0, shop.calculateShipping(0, false), DELTA);
    }

    @Test
    void negativerBestellwertWirftException() {
        assertThrows(IllegalArgumentException.class, () -> shop.calculateShipping(-1, false));
    }
}
