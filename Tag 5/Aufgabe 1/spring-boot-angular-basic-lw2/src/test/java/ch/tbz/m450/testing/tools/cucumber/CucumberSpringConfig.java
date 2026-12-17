package ch.tbz.m450.testing.tools.cucumber;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

// Verbindet Cucumber mit Spring: startet die ganze App auf einem zufälligen Port,
// damit die Steps echte HTTP-Requests an die REST-Endpunkte schicken können.
@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringConfig {
}
