# Übung 3 – Bank-Software

## Black-Box-Testfälle

| Nr. | Testfall                           | Erwartet                   | Ergebnis                         | OK? |
|-----|------------------------------------|----------------------------|----------------------------------|-----|
| 1   | Alle Konten anzeigen (`a`)         | Liste der Konten           | Liste wird angezeigt             | ✔   |
| 2   | Konto 1 öffnen                     | Kontodetails               | wie erwartet                     | ✔   |
| 3   | Konto 99 öffnen                    | Fehlermeldung              | „Konto nicht vorhanden“          | ✔   |
| 4   | Neues Konto mit Name und CHF       | Konto mit 0.00 CHF         | wie erwartet                     | ✔   |
| 5   | Neues Konto ohne Name, Währung XYZ | Fehlermeldung              | Konto wird trotzdem erstellt     | ✘   |
| 6   | 500 einzahlen                      | Saldo steigt um 500        | wie erwartet                     | ✔   |
| 7   | -500 einzahlen                     | Fehlermeldung              | Saldo sinkt                      | ✘   |
| 8   | 10 abheben                         | Saldo sinkt um 10          | wie erwartet                     | ✔   |
| 9   | Mehr als den Saldo abheben         | „Kontostand zu niedrig“    | wie erwartet                     | ✔   |
| 10  | -500 abheben                       | Fehlermeldung              | Saldo steigt                     | ✘   |
| 11  | Leere Eingabe im Kontomenü         | Fehlermeldung              | Programm stürzt ab               | ✘   |
| 12  | 100 USD an CHF-Konto überweisen    | Betrag wird umgerechnet    | wie erwartet                     | ✔   |
| 13  | 100 EUR an CHF-Konto überweisen    | Betrag wird umgerechnet    | keine Umrechnung                 | ✘   |
| 14  | Wechselkurs CHF → USD (`w`)        | Kurs wird angezeigt        | wie erwartet                     | ✔   |

5 von 14 Tests schlagen fehl, vor allem wegen fehlender Prüfung der Eingaben (negative Beträge, leere Eingaben) und der unvollständigen Währungsumrechnung.

## White-Box-Testfälle

| Klasse    | Methode            | Was testen                                    |
|-----------|--------------------|-----------------------------------------------|
| `Account` | `deposit()`        | positiver, negativer Betrag, 0                |
| `Account` | `withdraw()`       | Betrag kleiner, gleich und grösser als Saldo  |
| `Bank`    | `createAccount()`  | Konto ist danach in der Liste                 |
| `Bank`    | `getAccount()`     | existierende und nicht existierende Nummer    |
| `Bank`    | `deleteAccount()`  | Konto ist danach weg                          |
| `Counter` | `convertCurrency()`| alle Währungspaare                            |

## Verbesserungen

| Problem                                    | Verbesserung                          |
|--------------------------------------------|---------------------------------------|
| Negative Beträge sind erlaubt              | Betrag prüfen (muss > 0 sein)         |
| Leere Eingabe führt zum Absturz            | Vorher prüfen, ob Eingabe leer ist    |
| Geld als `double`                          | `BigDecimal` verwenden                |
| API-Key steht im Code                      | In Config-Datei auslagern             |
| Wechselkurse fest im Code und unvollständig| Kurse über die API holen              |
| Logik und Ein-/Ausgabe vermischt           | Aufteilen, damit man testen kann      |
| Keine Unit-Tests vorhanden                 | JUnit-Tests schreiben                 |

---

> **Hinweis:** Ich habe Claude (KI-Assistent von Anthropic) benutzt, um meinen Plaintext in Markdown umzuformatieren.
