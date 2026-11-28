package test;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.CatalogPage;
import support.DriveFactory;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogPomTest {
    private WebDriver driver;

    @BeforeEach
    void setUp(){
        driver = DriveFactory.createChromeDriver();
    }

    @AfterEach
    void tearDown(){
        if(driver != null){
            driver.quit();
        }
    }

    @Test
    @DisplayName("returns only matching catalog titles")
    void searchFindsOnlyMatchingProducts(){
        CatalogPage catalog = new CatalogPage(driver)
                .open()
                .searchFor("headphones", "Showing 1 product");
        List<String> titles = catalog.titles();
        List<Integer> prices = catalog.prices();

        assertAll(
                ()-> assertFalse(titles.isEmpty(),"search returned no products"),
                ()-> assertTrue(titles.stream().allMatch((title)-> title.toLowerCase().contains("headphone")),
                        "Search results should be related to headphones"),
                ()-> assertFalse(prices.isEmpty(),"search returned no products"),
                ()-> assertTrue(prices.stream().allMatch((price)-> price.equals(7999)),
                        "Search results should be related to headphones")

        );
    }


    @Test
    @DisplayName("Sort by price low to high")
    void sortLowToHigh() {

        List<Integer> prices = new CatalogPage(driver)
                .open()
                .sortBy("Price: Low to High")
                .prices();

        assertTrue(
                prices.equals(prices.stream().sorted().toList()),
                "Prices are not sorted ascending"
        );
    }

}
