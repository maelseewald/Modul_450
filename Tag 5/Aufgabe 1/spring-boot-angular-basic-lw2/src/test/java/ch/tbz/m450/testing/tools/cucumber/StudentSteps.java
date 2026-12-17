package ch.tbz.m450.testing.tools.cucumber;

import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.util.Map;

import static org.hamcrest.Matchers.hasItem;

// Step-Definitionen: jede Methode gehört zu einem Satz im students.feature.
// {string}/{int} im Satz werden von Cucumber automatisch als Parameter übergeben.
// Die HTTP-Requests macht RestAssured.
public class StudentSteps {

    @LocalServerPort
    private int port;

    private Response response;

    // Läuft vor jedem Szenario: RestAssured auf den zufälligen Port der App zeigen lassen.
    @Before
    public void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    // Endpunkt 1: GET /students (die App legt beim Start 5 Studenten an, z.B. "Jonas")
    @When("ich alle Studenten abfrage")
    public void ichFrageAlleStudentenAb() {
        response = RestAssured.get("/students");
    }

    // Endpunkt 2: POST /students mit JSON-Body
    @When("ich den Studenten {string} mit der E-Mail {string} erfasse")
    public void ichErfasseEinenStudenten(String name, String email) {
        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", name, "email", email))
                .post("/students");
    }

    @Then("ist der Statuscode {int}")
    public void istDerStatuscode(int status) {
        response.then().statusCode(status);
    }

    // JSON-Path "name" liefert alle Namen aus der Liste, hasItem prüft ob der gesuchte dabei ist.
    @Then("die Liste enthält den Studenten {string}")
    public void dieListeEnthaeltDenStudenten(String name) {
        response.then().body("name", hasItem(name));
    }
}
