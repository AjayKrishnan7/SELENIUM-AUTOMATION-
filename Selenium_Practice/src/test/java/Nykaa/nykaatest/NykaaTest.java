package Nykaa.nykaatest;

import Nykaa.nykaapages.HomePage;
import Nykaa.nykaapages.ProductPage;
import Nykaa.nykaapages.ProductViewPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import Nykaa.nykaasupport.DriveFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class NykaaTest {

    public static WebDriver driver;

@BeforeAll
static void setup()
    {
        driver = DriveFactory.chromeDriver();
    }

@AfterEach
    void close()
    {
        if(driver!= null)
        {
            driver.quit();
        }
    }

    @Test
    @DisplayName("FULL FLOW")
    void fullflow()
    {
        HomePage hp= new HomePage(driver);
        ProductPage pp= new ProductPage(driver);
        ProductViewPage pvp= new ProductViewPage(driver);

        hp.gotoHome();
        hp.HomeTitle();
        hp.SearchBar("headphones");

        pp.productHeading();
        pp.productClick();


        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource().contains("css-16g8ano"));


        pvp.cardHeading();
        pvp.addTocart();
        pvp.productButton();
//        pvp.qty();
//        assertEquals("1",pvp.qty());
//        pvp.cartHeading();

    }



}
