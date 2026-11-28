package test;

import config.Config;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.DriveFactory;


import static org.junit.jupiter.api.Assertions.*;

public class SmokeTest {
    private WebDriver driver;

    @BeforeEach
    void setup(){
        driver = DriveFactory.createChromeDriver();
    }

    @AfterEach
    void teardown(){
        if(driver != null){
            driver.quit();
        }
    }

    @Test
    @DisplayName("Product catalog loads in a real chrome session")
    void catalogLoads(){
        driver.get(Config.catalogUrl());
        By catalogHeading = By.cssSelector("[data-test='catalog-title']");

        assertAll(
                ()-> assertTrue(driver.getTitle().contains("Catalog")),
                ()-> assertTrue(driver.findElement(catalogHeading).isDisplayed()),
                ()-> assertEquals("Product Catalog", driver.findElement(catalogHeading).getText())
        );
    }

}

