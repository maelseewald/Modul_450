# Auftrag 1: Java Projekt

## 1. Java installieren
```
java -version
openjdk version "25.0.2" 2026-01-20 LTS
```

## 2. "Hello World" Programm schreiben und laufen lassen
Datei: `hello-world/HelloWorld.java`
```
cd hello-world
javac HelloWorld.java
java HelloWorld
# Ausgabe: Hello World
```

## 3. Maven installieren
```
brew install maven
mvn -version
Apache Maven 3.10.2
```

## 4. Erstes Projekt in Maven laufen lassen
Projekt erstellen:
```
mvn archetype:generate -DgroupId=com.example -DartifactId=my-app -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.4 -DinteractiveMode=false
```
Anpassungen in `my-app/pom.xml`:
- Java-Version von `1.7` auf `17` (`maven.compiler.release`), da JDK 25 nicht mehr für Java 7 kompilieren kann
- JUnit 4 durch JUnit 5 ersetzt
- `maven-compiler-plugin` (3.13.0) und `maven-surefire-plugin` (3.5.2) aktualisiert

Bauen und starten:
```
cd my-app
mvn clean install
java -cp target/classes com.example.App
# Ausgabe: Hello World!
```

## 5. (Challenge) Mit mvn die Tests laufen lassen
```
mvn test
```
Ergebnis:
```
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0 -- in com.example.AppTest
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0 -- in com.example.CalculatorTest
BUILD SUCCESS
```
`CalculatorTest` testet die Methode `add` der Klasse `Calculator` (positive Zahlen, Null, negative Zahlen, gemischt).
