# Auftrag 1 – Studenten-App und REST-Tests

Alle folgenden Befehle beginnen im Projektordner `spring-boot-angular-basic-lw2`.
Voraussetzungen: Java ab Version 17, Maven sowie Node.js/npm.

## App starten

Backend in einem Terminal starten und laufen lassen:

```sh
mvn spring-boot:run
```

Die API ist unter <http://localhost:8082/students> erreichbar.
Port 8082 wird verwendet, weil Port 8081 bereits durch eine andere lokale App belegt sein kann.

Frontend in einem zweiten Terminal starten:

```sh
cd src/main/js/my-app
npm install
npm start
```

Im Browser <http://localhost:4200> öffnen. Zum Anzeigen und Erfassen von Studenten
müssen beide Server laufen. Die H2-Datenbank liegt im Arbeitsspeicher; nach einem
Backend-Neustart sind wieder nur die fünf vorbereiteten Studenten vorhanden.

## Automatisierte Backend-Tests

Im Projektordner ausführen:

```sh
mvn test
```

Die Cucumber-Szenarien stehen in `src/test/resources/features/students.feature`.
Sie prüfen zwei REST-Endpunkte:

- `GET /students`: Status 200 und der vorbereitete Student „Jonas“ in der Liste.
- `POST /students`: Student „Mael“ wird gespeichert und danach mit `GET /students` nachgewiesen.

Die Tests starten ihr eigenes Backend auf einem zufälligen freien Port. Dafür
müssen weder das normale Backend noch Angular laufen. `mvn test` beendet den
Testserver nach dem Durchlauf und ersetzt daher nicht `mvn spring-boot:run`.

## Bei Verbindungs- oder CORS-Fehlern

Wenn das Backend mit „Port ... was already in use“ abbricht, läuft auf diesem Port
bereits ein anderer Dienst. Prüfe den Port mit `lsof -nP -iTCP:8082 -sTCP:LISTEN`.
Die Portnummer in `src/main/resources/application.properties` und die URL in
`src/main/js/my-app/src/app/service/student.service.ts` müssen zusammenpassen.
Nach einer Änderung am Backend muss dieses neu gestartet werden.

Der Controller erlaubt bereits Anfragen von `http://localhost:4200`.
Eine CORS-Meldung kann auch entstehen, wenn Angular versehentlich einen anderen
Dienst statt des Spring-Backends anspricht.
