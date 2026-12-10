package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AddressComparatorTest {

    private AddressComparator comparator;

    @BeforeEach
    void setUp() {
        comparator = new AddressComparator();
    }

    private Address adresse(String vorname, String nachname) {
        return new Address(0, vorname, nachname, null, null);
    }

    @Test
    void sortiertNachNachname() {
        Address meier = adresse("Max", "Meier");
        Address zimmermann = adresse("Anna", "Zimmermann");

        assertTrue(comparator.compare(meier, zimmermann) < 0);
        assertTrue(comparator.compare(zimmermann, meier) > 0);
    }

    @Test
    void gleicherNachname_sortiertNachVorname() {
        Address anna = adresse("Anna", "Meier");
        Address max = adresse("Max", "Meier");

        assertTrue(comparator.compare(anna, max) < 0);
    }

    @Test
    void gleicheNamen_sindGleich() {
        assertEquals(0, comparator.compare(adresse("Max", "Meier"), adresse("max", "MEIER")));
    }

    @Test
    void listeWirdRichtigSortiert() {
        List<Address> liste = new ArrayList<>(List.of(
                adresse("Max", "Zimmermann"),
                adresse("Max", "Meier"),
                adresse("Anna", "Meier")));

        liste.sort(comparator);

        assertEquals("Anna", liste.get(0).getFirstname());
        assertEquals("Max", liste.get(1).getFirstname());
        assertEquals("Zimmermann", liste.get(2).getLastname());
    }

    @Test
    void gleicherName_sortiertNachTelefonnummer() {
        Address a = new Address(0, "Max", "Meier", "0761111111", null);
        Address b = new Address(0, "Max", "Meier", "0792222222", null);

        assertTrue(comparator.compare(a, b) < 0);
    }

    @Test
    void gleicherNameUndTelefon_sortiertNachRegistrierungsdatum() {
        Address frueher = new Address(0, "Max", "Meier", "079", new Date(1000));
        Address spaeter = new Address(0, "Max", "Meier", "079", new Date(2000));

        assertTrue(comparator.compare(frueher, spaeter) < 0);
    }

    @Test
    void allesGleich_sortiertNachId() {
        Date datum = new Date();
        Address id1 = new Address(1, "Max", "Meier", "079", datum);
        Address id2 = new Address(2, "Max", "Meier", "079", datum);

        assertTrue(comparator.compare(id1, id2) < 0);
    }

    @Test
    void fehlendeTelefonnummer_kommtAmSchluss() {
        Address mitTelefon = new Address(0, "Max", "Meier", "079", null);
        Address ohneTelefon = new Address(0, "Max", "Meier", null, null);

        assertTrue(comparator.compare(mitTelefon, ohneTelefon) < 0);
    }
}
