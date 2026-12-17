# Auftrag 3 – Lasttest mit Postman

## Ausgangslage
Getestet wird das Spring-Boot-Backend aus Auftrag 1 (`spring-boot-angular-basic-lw2`). Es läuft lokal auf Port 8082, weil Port 8081 von einer anderen App belegt war. Die Daten liegen in einer H2-In-Memory-Datenbank, und beim Start legt die App 5 Studenten an (Jonas, Patrick, Yves, Peter, Ann). Belastet werden die zwei REST-Endpunkte `GET /students` und `POST /students`. Als Tool dient der Performance-Test (Collection Runner) von Postman. Postman und das Backend laufen beide auf demselben Mac.

| Request | Methode | URL | Body |
|---|---|---|---|
| Req 1 | GET | `http://localhost:8082/students` | – |
| Req 2 | POST | `http://localhost:8082/students` | `{ "name": "Last", "email": "last@tbz.ch" }` |

![GET /students](screenshots/01-get-students.png)
![POST /students](screenshots/02-post-student.png)

## Lauf 1 – normale Last (20 Virtual Users, Fixed, 1 min)
In diesem Lauf haben 20 virtuelle Benutzer eine Minute lang ohne Pause abwechselnd GET und POST ausgeführt. Insgesamt gingen 43'610 Requests an das Backend, also rund 740 pro Sekunde, mit einer durchschnittlichen Antwortzeit von 19 ms und 0 % Fehlern. Das Backend hat also alle Anfragen korrekt beantwortet. Im Diagramm sieht man aber, dass der Durchsatz von fast 2'000 auf rund 200 Requests pro Sekunde sinkt, während die Antwortzeit von wenigen Millisekunden auf über 40 ms steigt. Der Grund ist der POST-Request: Er hat in dieser Minute 21'811 neue Studenten gespeichert, und `GET /students` gibt bei jedem Aufruf die ganze Liste zurück. Je länger der Test läuft, desto grösser wird die Antwort, deshalb ist GET mit durchschnittlich 31 ms (max. 318 ms) deutlich langsamer als POST mit 9 ms.

![Lauf 1](screenshots/03-lauf1-20vu.png)

## Lauf 2 – grosse Last (100 Virtual Users, Spike, 1 min)
Im zweiten Lauf habe ich das Spike-Profil verwendet: Die Last startet tief, schnellt in der Mitte auf bis zu 100 virtuelle Benutzer hoch und fällt danach wieder ab. Das Backend wurde zwischen den Läufen nicht neu gestartet, die Datenbank enthielt also schon über 21'000 Studenten. Bis zum Screenshot wurden 17'100 Requests gesendet, wieder mit 0 % Fehlern, also lief das Backend auch unter grosser Last weiter. Die durchschnittliche Antwortzeit stieg aber auf 59 ms. Während der Spitze sprang sie im Diagramm auf mehrere hundert Millisekunden, und der langsamste GET-Request dauerte 1'082 ms. Der Durchsatz blieb dabei bei rund 300–370 Requests pro Sekunde und stieg trotz fünfmal mehr Benutzern nicht an. Das zeigt, dass das System an seiner Grenze war: Zusätzliche Benutzer müssen nur länger warten, statt mehr Arbeit zu erledigen. Nach dem Test enthielt die Datenbank 30'788 Studenten, und eine einzige GET-Antwort war rund 1.5 MB gross. Das erklärt, warum GET (Ø 84 ms) so viel langsamer ist als POST (Ø 33 ms).

![Lauf 2](screenshots/04-lauf2-100vu-spike.png)

*Hinweis: Der Screenshot von Lauf 2 entstand, während der Test noch lief („In Progress“). Die Werte sind deshalb ein Zwischenstand.*

## Fazit
Das Backend funktioniert auch unter grosser Last, denn in beiden Läufen gab es keinen einzigen Fehler. Mit steigender Last und wachsender Datenmenge wird es aber deutlich langsamer. Die Hauptursache ist, dass `GET /students` immer alle Datensätze auf einmal zurückgibt. Mit Paginierung (z. B. `?page=0&size=20`) bliebe die Antwort klein und die Antwortzeit konstant. Die Messwerte sind allerdings nur bedingt aussagekräftig: Postman meldete eine CPU-Auslastung von über 99 %, weil Lastgenerator und Backend auf demselben Rechner liefen. Der Rechner selbst hat also mitgebremst. Für genauere Resultate müsste die Last von einem anderen Rechner oder aus der Cloud kommen.
