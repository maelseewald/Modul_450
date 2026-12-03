# Auftrag 2: Exam.note() testen

`src/main/java/com/example/Exam.java` ist 1:1 von der Vorlage übernommen (inkl. Fehler).
Die Tests in `src/test/java/com/example/ExamTest.java` prüfen gegen die korrekte Formel:

```
Note = erzielte Punkte * 5 / mögliche Punkte + 1
```

## Tests ausführen
```
mvn test
```
Ergebnis: `Tests run: 10, Failures: 10` → alle Tests decken einen Fehler auf.

## Testfälle und Ergebnisse

| Test | Eingabe | Erwartet | Tatsächlich |
|---|---|---|---|
| maximalePunktzahlGibtNote6 | 60 / 60 | 6.0 | 5.0 |
| nullPunkteGibtNote1 | 0 / 60 | 1.0 | 0.0 |
| halbePunktzahlGibtNote3_5 | 30 / 60 | 3.5 | 2.0 |
| genuegendGibtNote4 | 36 / 60 | 4.0 | 3.0 |
| notenMitKommastellen | 45 / 60 | 4.75 | 3.0 |
| groesstmoeglichePunktzahl127 | 127 / 127 | 6.0 | 5.0 |
| punktzahlUeber127Moeglich | 150 / 150 | 6.0 | 5.0 |
| moeglichePunktzahlNullWirftException | 0 / 0 | IllegalArgumentException | ArithmeticException |
| negativePunktzahlWirftException | -10 / 60 | IllegalArgumentException | keine Exception (0.0) |
| mehrPunkteAlsMoeglichWirftException | 70 / 60 | IllegalArgumentException | keine Exception (5.0) |

## Gefundene Fehler

1. **Fehlendes `+ 1`**: Die Notenskala geht von 1 bis 6, die Formel liefert 0 bis 5.
2. **Ganzzahl-Division**: `(erzielte_punktzahl * 5) / mögliche_punktzahl` rechnet mit `int`.
   Die Kommastellen gehen verloren (z.B. 2.0 statt 2.5), erst danach wird zu `float` umgewandelt.
3. **Datentyp `byte`**: Maximal 127 Punkte möglich. Grössere Werte laufen über
   (`(byte) 150` = `-106`).
4. **Division durch 0**: Bei 0 möglichen Punkten stürzt die Methode mit einer `ArithmeticException` ab.
5. **Keine Eingabeprüfung**: Negative Punkte oder mehr Punkte als möglich werden nicht abgefangen.
