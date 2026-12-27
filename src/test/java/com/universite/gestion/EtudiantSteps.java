package com.universite.gestion;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import io.cucumber.spring.CucumberContextConfiguration;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class EtudiantSteps {
    @LocalServerPort int port;
    WebDriver driver;

    @Given("la page UniFlow est ouverte")
    public void ouvrir() {
        driver = new ChromeDriver(new ChromeOptions().addArguments("--headless=new"));
        driver.get("http://localhost:" + port);
    }

    @When("j'ajoute {string} avec l'email {string}")
    public void ajouter(String nom, String email) {
        driver.findElement(By.id("nom")).clear();
        driver.findElement(By.id("nom")).sendKeys(nom);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("ajouter")).click();
    }

    @Then("la page affiche {string}")
    public void verifier(String texte) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), texte));
    }

    @After
    public void fermer() {
        if (driver != null) driver.quit();
    }
}
