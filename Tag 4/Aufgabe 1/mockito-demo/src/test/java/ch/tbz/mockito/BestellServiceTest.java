package ch.tbz.mockito;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/*
  Ein Mock ist eine "Attrappe" (Fake), das eine echte Abhängigkeit
  ersetzt. Mockito.mock(Klasse.class) erzeugt zur Laufzeit ein Objekt, das
  das Interface / die Klasse implementiert, aber KEINE echte Logik enthält.

  Standardverhalten eines frischen Mocks:
    - Methoden tun nichts
    - Rückgabewerte sind "leer": 0 / 0.0 für Zahlen, false für boolean,
      null für Objekte, leere Liste für Collections

  WOZU?
    - Man testet NUR die eigene Klasse (hier: BestellService), isoliert von
      Datenbank, Netzwerk, Dateisystem usw.
    - Tests werden schnell, stabil und reproduzierbar.
    - Man kann Situationen simulieren, die mit echten Objekten schwer
      herzustellen sind (z.B. bestimmte Preise, Fehler, Exceptions).
 */
class BestellServiceTest {

    /**
     * Test 1: Der Mock liefert einen festgelegten Preis
     * Wir prüfen, ob BestellService richtig rechnet: 2.50 * 4 = 10.00
     */
    @Test
    void berechneGesamtpreis_liefertStueckpreisMalMenge() {
        //  Arrange
        // 1. Mock erstellen: ein "falsches" PreisRepository ohne Datenbank
        PreisRepository preisRepositoryMock = mock(PreisRepository.class);

        // 2. Verhalten festlegen: Fragt jemand nach dem Preis von "Apfel",
        //    soll der Mock 2.50 zurückgeben.
        when(preisRepositoryMock.findePreis("Apfel")).thenReturn(2.50);

        // 3. Mock in die zu testende Klasse "injizieren"
        BestellService service = new BestellService(preisRepositoryMock);

        //  Act
        double gesamtpreis = service.berechneGesamtpreis("Apfel", 4);

        //  Assert
        // Ergebnis prüfen
        assertEquals(10.00, gesamtpreis, 0.001);

        // Zusätzlich prüfen, dass der Service den Mock genau einmal mit
        // "Apfel" gefragt hat
        verify(preisRepositoryMock, times(1)).findePreis("Apfel");
    }

    /**
     * Test 2: Bei ungültiger Menge darf das Repository gar nciht abgefragt werden.
     * Hier dient der Mock hauptsächlich dazu, mit verify zu prüfen,
     * dass eine Methode nicht aufgerufen wurde, das geht mit einem echten
     * Objekt nicht so einfach.
     */
    @Test
    void berechneGesamtpreis_ungueltigeMenge_wirftExceptionUndFragtRepositoryNichtAb() {
        // Arrange
        PreisRepository preisRepositoryMock = mock(PreisRepository.class);
        BestellService service = new BestellService(preisRepositoryMock);

        // Act & Assert
        // Menge 0 ist ungültig = IllegalArgumentException erwartet
        assertThrows(IllegalArgumentException.class,
                () -> service.berechneGesamtpreis("Apfel", 0));

        // Der Mock merkt sich jeden Aufruf. Mit never prüfen wir, dass
        // findePreis mit keinem String aufgerufen wurde.
        verify(preisRepositoryMock, never()).findePreis(anyString());
    }
}
