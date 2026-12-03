# Aufgabe3 – Onlineshop

Dieses Maven-Projekt verwendet Java 21 und JUnit 5. Schreibe eigene Unit-Tests für das erwartete Verhalten und korrigiere die Fehler, die du dabei findest. Mit `mvn test` führst du deine Tests aus.

## `calculatePrice(double price, int quantity, double discount)`

Die Methode multipliziert den Stückpreis in CHF mit der Menge und zieht den prozentualen Rabatt vom Gesamtpreis ab. Der Stückpreis darf null sein, die Menge muss mindestens 1 betragen und der Rabatt darf zwischen 0 und 100 Prozent liegen, einschliesslich beider Grenzen. Negative Preise, kleinere Mengen und Rabatte ausserhalb dieses Bereichs lösen eine `IllegalArgumentException` aus.

## `calculateShipping(double orderValue, boolean express)`

Bei Normalversand (`express == false`) betragen die Versandkosten CHF 5. Ab einem Bestellwert von CHF 100 ist der Normalversand kostenlos. Expressversand kostet bei jedem gültigen Bestellwert CHF 15. Ein Bestellwert von CHF 0 ist gültig. Negative Bestellwerte lösen bei beiden Versandarten eine `IllegalArgumentException` aus.

Beide Methoden geben den Geldbetrag in CHF auf zwei Nachkommastellen gerundet zurück.
