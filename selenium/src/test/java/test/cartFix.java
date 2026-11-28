package test;

import config.Config;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.ProductPage;

import java.time.Duration;

import static support.DriveFactory.createChromeDriver;

public class cartFix {
    private WebDriver driver;
    private WebDriverWait wait;


    @BeforeEach
    void cartflow()
    {
        driver = createChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(Config.catalogUrl());
    }

    @AfterEach
    void tearup()
    {
        if(driver!=null)
        {
            driver.quit();
        }
    }

    @Test
    void Fake()
    {
        ProductPage pg = new ProductPage(driver);
        pg.addToCart();

    }

}
