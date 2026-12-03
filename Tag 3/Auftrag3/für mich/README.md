# Aufgabe3 – Onlineshop

Dieses Maven-Projekt verwendet Java 21 und JUnit 5. Schreibe eigene Unit-Tests für das erwartete Verhalten und korrigiere die Fehler, die du dabei findest. Mit `mvn test` führst du deine Tests aus.

## `calculatePrice(double price, int quantity, double discount)`

Die Methode multipliziert den Stückpreis in CHF mit der Menge und zieht den prozentualen Rabatt vom Gesamtpreis ab. Der Stückpreis darf null sein, die Menge muss mindestens 1 betragen und der Rabatt darf zwischen 0 und 100 Prozent liegen, einschliesslich beider Grenzen. Negative Preise, kleinere Mengen und Rabatte ausserhalb dieses Bereichs lösen eine `IllegalArgumentException` aus.

## `calculateShipping(double orderValue, boolean express)`

Bei Normalversand (`express == false`) betragen die Versandkosten CHF 5. Ab einem Bestellwert von CHF 100 ist der Normalversand kostenlos. Expressversand kostet bei jedem gültigen Bestellwert CHF 15. Ein Bestellwert von CHF 0 ist gültig. Negative Bestellwerte lösen bei beiden Versandarten eine `IllegalArgumentException` aus.

Beide Methoden geben den Geldbetrag in CHF auf zwei Nachkommastellen gerundet zurück.

---

# Testfälle

Tests: `src/test/java/ch/m450/onlineshop/OnlineShopTest.java` – ausführen mit `mvn test`.

## Logische Testfälle

### `calculatePrice(price, quantity, discount)`

| ID | Bedingung | Erwartetes Resultat |
|---|---|---|
| P1 | Preis > 0, Menge ≥ 1, Rabatt = 0 | Preis × Menge |
| P2 | Preis > 0, Menge ≥ 1, 0 < Rabatt < 100 | Preis × Menge − Rabatt in % |
| P3 | Preis = 0 (Grenzwert) | 0, keine Exception |
| P4 | Preis < 0 | IllegalArgumentException |
| P5 | Menge = 1 (Grenzwert) | Preis × 1 |
| P6 | Menge < 1 | IllegalArgumentException |
| P7 | Rabatt = 100 (Grenzwert) | 0 |
| P8 | Rabatt > 100 | IllegalArgumentException |
| P9 | Rabatt < 0 | IllegalArgumentException |
| P10 | Resultat mit mehr als 2 Nachkommastellen | auf 2 Stellen gerundet |

### `calculateShipping(orderValue, express)`

| ID | Bedingung | Erwartetes Resultat |
|---|---|---|
| S1 | Normalversand, 0 ≤ Bestellwert < 100 | 5 CHF |
| S2 | Normalversand, Bestellwert = 100 (Grenzwert) | 0 CHF |
| S3 | Normalversand, Bestellwert > 100 | 0 CHF |
| S4 | Express, Bestellwert < 100 | 15 CHF |
| S5 | Express, Bestellwert ≥ 100 | 15 CHF |
| S6 | Bestellwert = 0 (Grenzwert) | gültig, 5 CHF |
| S7 | Normalversand, Bestellwert < 0 | IllegalArgumentException |
| S8 | Express, Bestellwert < 0 | IllegalArgumentException |

## Konkrete Testfälle

| ID | JUnit-Test | Eingabe | Erwartet | Tatsächlich | Status |
|---|---|---|---|---|---|
| P1 | preisMalMenge | `calculatePrice(20, 3, 0)` | 60.0 | 60.0 | ✅ |
| P2 | rabattWirdProzentualAbgezogen | `calculatePrice(100, 1, 10)` | 90.0 | 0.0 | ❌ |
| P3 | preisNullIstGueltig | `calculatePrice(0, 1, 0)` | 0.0 | Exception | ❌ |
| P4 | negativerPreisWirftException | `calculatePrice(-1, 1, 0)` | Exception | Exception | ✅ |
| P5 | mengeEinsIstGueltig | `calculatePrice(20, 1, 0)` | 20.0 | 20.0 | ✅ |
| P6 | mengeNullWirftException | `calculatePrice(20, 0, 0)` | Exception | 0.0 | ❌ |
| P7 | rabatt100IstGueltig | `calculatePrice(20, 1, 100)` | 0.0 | Exception | ❌ |
| P8 | rabattUeber100WirftException | `calculatePrice(20, 1, 101)` | Exception | Exception | ✅ |
| P9 | negativerRabattWirftException | `calculatePrice(20, 1, -1)` | Exception | Exception | ✅ |
| P10 | preisWirdAufZweiNachkommastellenGerundet | `calculatePrice(1.234, 1, 0)` | 1.23 | 1.2 | ❌ |
| S1 | normalversandUnter100Kostet5 | `calculateShipping(50, false)` | 5.0 | 5.0 | ✅ |
| S2 | normalversandAb100IstGratis | `calculateShipping(100, false)` | 0.0 | 5.0 | ❌ |
| S3 | normalversandUeber100IstGratis | `calculateShipping(150, false)` | 0.0 | 0.0 | ✅ |
| S4 | expressversandKostet15 | `calculateShipping(50, true)` | 15.0 | 10.0 | ❌ |
| S5 | expressversandAuchUeber100Kostet15 | `calculateShipping(150, true)` | 15.0 | 10.0 | ❌ |
| S6 | bestellwertNullIstGueltig | `calculateShipping(0, false)` | 5.0 | Exception | ❌ |
| S7 | negativerBestellwertWirftException | `calculateShipping(-1, false)` | Exception | Exception | ✅ |
| S8 | negativerBestellwertExpressWirftException | `calculateShipping(-1, true)` | Exception | Exception | ✅ |

**Resultat:** 18 Tests, 9 fehlgeschlagen → 8 verschiedene Fehler gefunden (S4 und S5 zeigen denselben Fehler).
