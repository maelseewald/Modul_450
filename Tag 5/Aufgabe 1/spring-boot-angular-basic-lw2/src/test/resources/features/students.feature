# Fachlich lesbare Testfälle. Jeder Satz wird in StudentSteps.java auf Java-Code gemappt.
Feature: Student REST API

  Scenario: Alle Studenten lesen mit GET /students
    When ich alle Studenten abfrage
    Then ist der Statuscode 200
    And die Liste enthält den Studenten "Jonas"

  Scenario: Neuen Studenten erfassen mit POST /students
    When ich den Studenten "Mael" mit der E-Mail "mael@tbz.ch" erfasse
    Then ist der Statuscode 200
    When ich alle Studenten abfrage
    Then die Liste enthält den Studenten "Mael"
