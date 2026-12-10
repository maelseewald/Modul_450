package ch.tbz.m450.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AddressTest {

    private Date datum;
    private Address address;

    @BeforeEach
    void setUp() {
        datum = new Date();
        address = new Address(1, "Max", "Muster", "0791234567", datum);
    }

    @Test
    void adresseErstellen_mitKonstruktor_setztAlleWerte() {
        assertEquals(1, address.getId());
        assertEquals("Max", address.getFirstname());
        assertEquals("Muster", address.getLastname());
        assertEquals("0791234567", address.getPhonenumber());
        assertEquals(datum, address.getRegistrationDate());
    }

    @Test
    void adresseErstellen_ohneWerte_istLeer() {
        Address leer = new Address();

        assertEquals(0, leer.getId());
        assertNull(leer.getFirstname());
        assertNull(leer.getLastname());
    }

    @Test
    void setter_aendertWerte() {
        address.setFirstname("Anna");
        address.setPhonenumber("0761111111");

        assertEquals("Anna", address.getFirstname());
        assertEquals("0761111111", address.getPhonenumber());
    }
}
