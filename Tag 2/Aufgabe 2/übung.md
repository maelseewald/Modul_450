# Übung 2 – Lösung

Überlegen Sie sich, welche dieser Methoden eine Blackbox-, Whitebox- oder Graybox-Methode ist.

| Nr. | Situation                                                            | Methode      | Begründung                                                                                                                                                                                                      |
| --- | -------------------------------------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1   | Login auf einer Webseite                                             | **Blackbox** | Man sieht nur die Eingabe (Benutzername, Passwort) und das Ergebnis (Login klappt oder nicht). Vom Code weiss man nichts.                                                                                       |
| 2   | Unit Tests zur Klasse eines Arbeitskollegen                          | **Whitebox** | Man hat den Quellcode und schreibt die Tests gezielt auf dessen Logik (Verzweigungen, Methoden).                                                                                                                |
| 3   | Funktion über das Terminal ausführen                                 | **Blackbox** | Man ruft die Funktion auf und sieht nur die Ausgabe. Was intern passiert, sieht man nicht.                                                                                                                      |
| 4   | Mit einer API-Dokumentation die richtigen Daten holen                | **Graybox**  | Man kennt die Schnittstelle teilweise (Endpunkte, Parameter, Datenformate), aber nicht die Implementierung dahinter.                                                                                            |
| 5   | Klasse testen, die von einer Klasse aus einem Software-Paket abhängt | **Graybox**  | Die eigene Klasse kennt man (Whitebox), das fremde Paket ist eine Blackbox. Zusammen ergibt das eine Mischung.                                                                                                  |
| 6   | Nur Anforderungen, daraus End-to-End-Tests schreiben                 | **Blackbox** | Man testet nur gegen die Spezifikation, ohne Einblick in den Code.                                                                                                                                              |
| 7   | Kompletter Zugriff auf eine Funktion über eine API                   | **Whitebox** | „Kompletter Zugriff“ heisst, dass man auch das Innere der Funktion kennt. Bekommt man nur die Schnittstelle, wäre es Graybox.                                                                                   |
| 8   | Einfache Frage an ein LLM, Antwort zurück                            | **Blackbox** | Man gibt nur etwas ein und erhält eine Ausgabe, ohne Einblick ins Modell.                                                                                                                                       |
| 9   | Ganzes LLM lokal, einfache Frage stellen                             | **Graybox**  | Man hat das Modell bei sich (Gewichte, Architektur, Konfiguration), nutzt es hier aber nur über Ein- und Ausgabe. Ausserdem lassen sich die inneren Abläufe eines neuronalen Netzes kaum direkt nachvollziehen. |
| 10  | Webseite anpingen                                                    | **Blackbox** | Man prüft nur, ob der Server antwortet. Über das Innere erfährt man nichts.                                                                                                                                     |

## Faustregel

- **Blackbox:** nur Eingabe und Ausgabe, kein Wissen über das Innere.
- **Whitebox:** voller Einblick in Code und Logik.
- **Graybox:** teilweises Wissen, zum Beispiel über Doku, Schnittstellen oder Architektur, oder eine Mischung aus bekannten und unbekannten Teilen.

> **Hinweis:** Bei den Nummern 3, 7 und 9 kann man auch anders argumentieren. Wichtig ist, dass die Zuordnung begründet wird. Zum Beispiel wird Nummer 3 zu Graybox, wenn man die Signatur der Funktion kennt.

---

> **Hinweis:** Ich habe Claude (KI-Assistent von Anthropic) benutzt, um meinen Plaintext in Markdown umzuformatieren.
