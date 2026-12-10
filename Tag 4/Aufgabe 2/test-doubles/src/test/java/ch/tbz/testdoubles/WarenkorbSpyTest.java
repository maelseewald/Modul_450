package ch.tbz.testdoubles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

class WarenkorbSpyTest {

    @Test
    void spy_fuehrtEchteLogikAus() {
        // Spy um ein echtes Warenkorb-Objekt legen
        Warenkorb warenkorbSpy = spy(new Warenkorb());

        // Echte Methode aufrufen
        warenkorbSpy.hinzufuegen("Apfel");

        // Die echte Logik lief: 1 Artikel im Warenkorb (ein Mock hätte 0 geliefert)
        assertEquals(1, warenkorbSpy.anzahl());

        // Der Spy hat den Aufruf aufgezeichnet
        verify(warenkorbSpy).hinzufuegen("Apfel");
    }
}
