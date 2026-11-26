# Übung 1 – Testfälle Rabattregeln Verkaufssoftware

## Anforderung

| Kaufpreis (CHF)           | Rabatt |
| ------------------------- | ------ |
| unter 15'000              | 0 %    |
| 15'000 bis und mit 20'000 | 5 %    |
| über 20'000, unter 25'000 | 7 %    |
| ab 25'000                 | 8.5 %  |

---

## 1. Abstrakte Testfälle

| ID  | Eingabe: Kaufpreis _x_ (CHF) | Erwartetes Ergebnis      |
| --- | ---------------------------- | ------------------------ |
| A1  | x ≤ 0                        | Fehlermeldung (ungültig) |
| A2  | 0 < x < 15'000               | 0 % Rabatt               |
| A3  | 15'000 ≤ x ≤ 20'000          | 5 % Rabatt               |
| A4  | 20'000 < x < 25'000          | 7 % Rabatt               |
| A5  | x ≥ 25'000                   | 8.5 % Rabatt             |

---

## 2. Konkrete Testfälle

| ID  | Abstr. TF | Kaufpreis (CHF) | Erwarteter Rabatt |
| --- | --------- | --------------- | ----------------- |
| K1  | A1        | -1'000.00       | Fehlermeldung     |
| K2  | A1        | 0.00            | Fehlermeldung     |
| K3  | A2        | 0.05            | 0 %               |
| K4  | A2        | 10'000.00       | 0 %               |
| K5  | A2        | 14'999.95       | 0 %               |
| K6  | A3        | 15'000.00       | 5 %               |
| K7  | A3        | 17'500.00       | 5 %               |
| K8  | A3        | 20'000.00       | 5 %               |
| K9  | A4        | 20'000.05       | 7 %               |
| K10 | A4        | 22'000.00       | 7 %               |
| K11 | A4        | 24'999.95       | 7 %               |
| K12 | A5        | 25'000.00       | 8.5 %             |
| K13 | A5        | 30'000.00       | 8.5 %             |
| K14 | A5        | 100'000.00      | 8.5 %             |

---

> **Hinweis:** Ich habe Claude (KI-Assistent von Anthropic) benutzt, um meinen Plaintext in Markdown umzuformatieren.
