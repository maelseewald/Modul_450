package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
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
}
